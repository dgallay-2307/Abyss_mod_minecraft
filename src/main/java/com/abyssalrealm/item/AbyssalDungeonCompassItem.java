package com.abyssalrealm.item;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.world.structure.DungeonSpawner;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class AbyssalDungeonCompassItem extends Item {
    private static final String MODE_KEY = "TargetColosseum";

    public AbyssalDungeonCompassItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        NbtCompound nbt = stack.getOrCreateNbt();

        if (user.isSneaking()) {
            boolean wantColosseum = !nbt.getBoolean(MODE_KEY);
            nbt.putBoolean(MODE_KEY, wantColosseum);
            if (!world.isClient()) {
                String targetName = wantColosseum ? "Grand Colisée Astral" : "Grand Manoir Englouti";
                user.sendMessage(Text.literal("✦ Boussole calée sur : " + targetName).formatted(Formatting.GOLD), true);
                world.playSound(null, user.getX(), user.getY(), user.getZ(),
                        SoundEvents.UI_BUTTON_CLICK.value(), SoundCategory.PLAYERS, 0.8F, 1.3F);
            }
            return TypedActionResult.success(stack, world.isClient());
        }

        if (!world.isClient() && world instanceof ServerWorld serverWorld) {
            if (!world.getRegistryKey().equals(AbyssalRealm.ABYSSAL_REALM_WORLD_KEY)) {
                user.sendMessage(Text.literal("Cette boussole ne résonne que dans le Royaume Abyssal.").formatted(Formatting.RED), true);
                return TypedActionResult.fail(stack);
            }

            boolean wantColosseum = nbt.getBoolean(MODE_KEY);
            BlockPos nearest = DungeonSpawner.findNearestDungeon(serverWorld, user.getBlockPos(), !wantColosseum);
            if (nearest != null) {
                double dx = nearest.getX() - user.getX();
                double dz = nearest.getZ() - user.getZ();
                int dist = (int) Math.hypot(dx, dz);
                String dir = cardinalDirection(dx, dz);
                String name = wantColosseum ? "Colisée Astral" : "Manoir Englouti";

                user.sendMessage(
                        Text.literal("✦ " + name + " : ").formatted(Formatting.LIGHT_PURPLE)
                                .append(Text.literal(dist + " blocs vers " + dir).formatted(Formatting.AQUA))
                                .append(Text.literal(" (X=" + nearest.getX() + ", Z=" + nearest.getZ() + ")").formatted(Formatting.GOLD)),
                        true
                );

                // Spawn glowing guiding particles pointing toward the dungeon!
                Vec3d eye = user.getEyePos();
                Vec3d guide = new Vec3d(dx, 0.0, dz).normalize();
                for (int i = 1; i <= 10; i++) {
                    Vec3d pt = eye.add(guide.multiply(i * 0.75));
                    serverWorld.spawnParticles(ParticleTypes.END_ROD, pt.x, pt.y - 0.2, pt.z, 1, 0.04, 0.04, 0.04, 0.0);
                }
                world.playSound(null, user.getX(), user.getY(), user.getZ(),
                        SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.PLAYERS, 1.0F, 1.2F);
            }
        }

        user.getItemCooldownManager().set(this, 30);
        return TypedActionResult.success(stack, world.isClient());
    }

    private static String cardinalDirection(double dx, double dz) {
        double angle = Math.toDegrees(Math.atan2(dz, dx));
        if (angle < 0) angle += 360.0;
        if (angle >= 337.5 || angle < 22.5) return "l'Est";
        if (angle < 67.5) return "le Sud-Est";
        if (angle < 112.5) return "le Sud";
        if (angle < 157.5) return "le Sud-Ouest";
        if (angle < 202.5) return "l'Ouest";
        if (angle < 247.5) return "le Nord-Ouest";
        if (angle < 292.5) return "le Nord";
        return "le Nord-Est";
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        boolean colosseum = stack.hasNbt() && stack.getNbt().getBoolean(MODE_KEY);
        tooltip.add(Text.literal("Cible actuelle : " + (colosseum ? "Colisée Astral" : "Manoir Englouti")).formatted(Formatting.GOLD));
        tooltip.add(Text.literal("Clic-Droit : Indique la direction & distance du donjon").formatted(Formatting.AQUA));
        tooltip.add(Text.literal("Sneak + Clic-Droit : Changer de donjon ciblé").formatted(Formatting.GRAY));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
