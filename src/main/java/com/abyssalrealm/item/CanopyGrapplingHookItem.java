package com.abyssalrealm.item;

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
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CanopyGrapplingHookItem extends Item {
    public CanopyGrapplingHookItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        Vec3d start = user.getEyePos();
        Vec3d look = user.getRotationVec(1.0F);
        Vec3d maxEnd = start.add(look.multiply(28.0));

        HitResult hit = world.raycast(new RaycastContext(
                start, maxEnd, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, user
        ));

        if (hit.getType() == HitResult.Type.MISS) {
            if (!world.isClient()) {
                user.sendMessage(Text.literal("Aucun point d'accroche à portée (28 blocs).").formatted(Formatting.GRAY), true);
            }
            return TypedActionResult.fail(stack);
        }

        Vec3d target = hit.getPos();
        Vec3d pull = target.subtract(user.getPos());
        double dist = Math.min(pull.length(), 28.0);
        Vec3d dir = pull.normalize();
        double speed = Math.min(2.35, 0.95 + dist * 0.065);

        user.setVelocity(dir.x * speed, Math.max(0.35, dir.y * speed + 0.25), dir.z * speed);
        user.velocityModified = true;
        user.fallDistance = 0.0F;

        if (!world.isClient()) {
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ENTITY_FISHING_BOBBER_RETRIEVE, SoundCategory.PLAYERS, 1.1F, 1.35F);
            if (world instanceof ServerWorld sw) {
                int steps = Math.max(10, (int) (dist * 2));
                for (int i = 0; i <= steps; i++) {
                    double t = i / (double) steps;
                    Vec3d p = start.lerp(target, t);
                    sw.spawnParticles(ParticleTypes.END_ROD, p.x, p.y, p.z, 1, 0, 0, 0, 0);
                    if (i % 2 == 0) {
                        sw.spawnParticles(ParticleTypes.PORTAL, p.x, p.y, p.z, 1, 0.05, 0.05, 0.05, 0.01);
                    }
                }
            }
            stack.damage(1, user, p -> p.sendToolBreakStatus(hand));
        }

        user.getItemCooldownManager().set(this, 25); // 1.25s cooldown
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("Clic-Droit : Se tracte vers un bloc/plafond (28 blocs)").formatted(Formatting.AQUA));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
