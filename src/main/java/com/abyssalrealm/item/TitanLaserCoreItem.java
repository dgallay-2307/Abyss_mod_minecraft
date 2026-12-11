package com.abyssalrealm.item;

import com.abyssalrealm.entity.attack.TitanLaserBeamEntity;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.LivingEntity;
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
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TitanLaserCoreItem extends Item {
    public TitanLaserCoreItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient()) {
            Vec3d start = user.getEyePos().subtract(0.0, 0.2, 0.0);
            Vec3d dir = user.getRotationVec(1.0F).normalize();
            Vec3d maxEnd = start.add(dir.multiply(22.0));

            HitResult blockHit = world.raycast(new RaycastContext(
                    start, maxEnd, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, user
            ));
            Vec3d end = blockHit.getType() == HitResult.Type.MISS ? maxEnd : blockHit.getPos();

            TitanLaserBeamEntity beam = new TitanLaserBeamEntity(world, start, end);
            world.spawnEntity(beam);

            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ENTITY_WARDEN_SONIC_BOOM, SoundCategory.PLAYERS, 1.4F, 1.05F);

            double dist = start.distanceTo(end);
            Set<LivingEntity> hitTargets = new HashSet<>();
            for (double d = 1.0; d <= dist; d += 0.8) {
                Vec3d pt = start.add(dir.multiply(d));
                if (world instanceof ServerWorld sw && ((int) (d * 2)) % 2 == 0) {
                    sw.spawnParticles(ParticleTypes.DRAGON_BREATH, pt.x, pt.y, pt.z, 2, 0.12, 0.12, 0.12, 0.02);
                }
                Box stepBox = Box.of(pt, 1.6, 1.6, 1.6);
                for (LivingEntity target : world.getNonSpectatingEntities(LivingEntity.class, stepBox)) {
                    if (target != user && !target.isTeammate(user) && hitTargets.add(target)) {
                        target.damage(world.getDamageSources().sonicBoom(user), 16.0F);
                        target.takeKnockback(1.2, -dir.x, -dir.z);
                        if (world instanceof ServerWorld sw) {
                            sw.spawnParticles(ParticleTypes.SONIC_BOOM, target.getX(), target.getY() + 1.0, target.getZ(), 1, 0, 0, 0, 0);
                        }
                    }
                }
            }
            stack.damage(1, user, p -> p.sendToolBreakStatus(hand));
        }

        user.getItemCooldownManager().set(this, 100); // 5s cooldown
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("Clic-Droit : Tire le Rayon Laser Sonique 3D du Titan").formatted(Formatting.LIGHT_PURPLE));
        tooltip.add(Text.literal("Transperce tous les ennemis sur 22 blocs (16 dégâts)").formatted(Formatting.AQUA));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
