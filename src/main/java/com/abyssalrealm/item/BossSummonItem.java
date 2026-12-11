package com.abyssalrealm.item;

import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.entity.boss.ForgedTitanBossEntity;
import com.abyssalrealm.entity.boss.VoidArchonBossEntity;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BossSummonItem extends Item {
    private final boolean summonTitan;

    public BossSummonItem(Settings settings, boolean summonTitan) {
        super(settings);
        this.summonTitan = summonTitan;
    }

    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient()) {
            Vec3d look = user.getRotationVec(1.0F);
            Vec3d horiz = new Vec3d(look.x, 0.0, look.z);
            if (horiz.lengthSquared() < 1e-4) {
                horiz = new Vec3d(1.0, 0.0, 0.0);
            }
            horiz = horiz.normalize();
            double sx = user.getX() + horiz.x * 6.0;
            double sy = user.getY() + 0.5;
            double sz = user.getZ() + horiz.z * 6.0;

            if (summonTitan) {
                ForgedTitanBossEntity titan = new ForgedTitanBossEntity(ModEntities.FORGED_TITAN, world);
                titan.refreshPositionAndAngles(sx, sy, sz, user.getYaw() + 180.0F, 0.0F);
                world.spawnEntity(titan);
                user.sendMessage(Text.literal("✦ Le Titan Forgé s'éveille devant vous !").formatted(Formatting.RED, Formatting.BOLD), true);
            } else {
                VoidArchonBossEntity archon = new VoidArchonBossEntity(ModEntities.VOID_ARCHON, world);
                archon.refreshPositionAndAngles(sx, sy, sz, user.getYaw() + 180.0F, 0.0F);
                world.spawnEntity(archon);
                user.sendMessage(Text.literal("✦ L'Archonte du Vide répond à votre appel !").formatted(Formatting.DARK_PURPLE, Formatting.BOLD), true);
            }

            world.playSound(null, sx, sy, sz, SoundEvents.ENTITY_WITHER_SPAWN, SoundCategory.HOSTILE, 1.3F, 0.85F);
            if (world instanceof ServerWorld sw) {
                sw.spawnParticles(ParticleTypes.DRAGON_BREATH, sx, sy + 1.5, sz, 60, 1.6, 1.8, 1.6, 0.12);
                sw.spawnParticles(ParticleTypes.END_ROD, sx, sy + 1.5, sz, 35, 1.4, 1.6, 1.4, 0.1);
            }

            if (!user.getAbilities().creativeMode) {
                stack.decrement(1);
            }
        }
        user.getItemCooldownManager().set(this, 100);
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        if (summonTitan) {
            tooltip.add(Text.literal("Clic-Droit : Invoque Le Titan Forgé devant vous").formatted(Formatting.RED));
        } else {
            tooltip.add(Text.literal("Clic-Droit : Invoque L'Archonte du Vide devant vous").formatted(Formatting.LIGHT_PURPLE));
        }
        super.appendTooltip(stack, world, tooltip, context);
    }
}
