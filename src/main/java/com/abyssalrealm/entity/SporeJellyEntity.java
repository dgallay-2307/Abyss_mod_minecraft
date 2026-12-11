package com.abyssalrealm.entity;

import com.abyssalrealm.block.ModBlocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class SporeJellyEntity extends PathAwareEntity {
    private Vec3d driftDir = Vec3d.ZERO;
    private int driftTimer = 0;

    public SporeJellyEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
        this.setNoGravity(true);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 14.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.18)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.22);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(2, new LookAroundGoal(this));
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        if (!this.getWorld().isClient()) {
            if (--driftTimer <= 0) {
                driftTimer = 40 + this.random.nextInt(50);
                double dx = (this.random.nextDouble() - 0.5) * 0.12;
                double dy = (this.random.nextDouble() - 0.48) * 0.08;
                double dz = (this.random.nextDouble() - 0.5) * 0.12;
                if (this.getY() < 34) dy = Math.abs(dy) + 0.04;
                if (this.getY() > 125) dy = -Math.abs(dy) - 0.04;
                driftDir = new Vec3d(dx, dy, dz);
            }
            this.setVelocity(this.getVelocity().lerp(driftDir, 0.12));
            this.velocityModified = true;
        } else if (this.random.nextInt(3) == 0) {
            this.getWorld().addParticle(ParticleTypes.GLOW,
                    this.getX() + (this.random.nextDouble() - 0.5) * 0.6,
                    this.getY() + 0.3,
                    this.getZ() + (this.random.nextDouble() - 0.5) * 0.6,
                    0.0, -0.02, 0.0);
        }
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        boolean mushroom = stack.isOf(ModBlocks.GLOWING_ABYSS_MUSHROOM.asItem());
        if (!this.getWorld().isClient()) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 300, 0));
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 300, 0));
            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.NEUTRAL, 1.0F, 1.4F);
            if (mushroom && !player.getAbilities().creativeMode) {
                stack.decrement(1);
                this.heal(6.0F);
            }
        } else {
            for (int i = 0; i < 12; i++) {
                this.getWorld().addParticle(ParticleTypes.GLOW,
                        this.getX() + (this.random.nextDouble() - 0.5) * 1.2,
                        this.getY() + this.random.nextDouble(),
                        this.getZ() + (this.random.nextDouble() - 0.5) * 1.2,
                        0.0, 0.04, 0.0);
            }
        }
        return ActionResult.success(this.getWorld().isClient());
    }

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, net.minecraft.entity.damage.DamageSource damageSource) {
        return false;
    }
}
