package com.abyssalrealm.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class EmberCrowEntity extends PathAwareEntity {
    private int fleeTicks = 0;

    public EmberCrowEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 10.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.24)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.36);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new WanderAroundFarGoal(this, 0.8));
        this.goalSelector.add(2, new LookAroundGoal(this));
    }

    @Override
    public boolean isFireImmune() {
        return true;
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        PlayerEntity nearest = this.getWorld().getClosestPlayer(this, 6.0);
        if (!this.getWorld().isClient()) {
            if (nearest != null && fleeTicks <= 0) {
                fleeTicks = 35;
                Vec3d away = this.getPos().subtract(nearest.getPos()).normalize();
                this.setVelocity(away.x * 0.45, 0.42, away.z * 0.45);
                this.velocityModified = true;
                this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                        SoundEvents.ENTITY_PARROT_FLY, SoundCategory.AMBIENT, 0.8F, 0.65F);
            }
            if (fleeTicks > 0) {
                fleeTicks--;
                if (!this.isOnGround() && this.getVelocity().y < 0.0) {
                    this.setVelocity(this.getVelocity().multiply(1.0, 0.55, 1.0));
                }
            }
        } else if (!this.isOnGround() && this.random.nextInt(2) == 0) {
            this.getWorld().addParticle(ParticleTypes.ASH, this.getX(), this.getY() + 0.2, this.getZ(), 0, -0.02, 0);
            if (this.random.nextInt(4) == 0) {
                this.getWorld().addParticle(ParticleTypes.FLAME, this.getX(), this.getY() + 0.2, this.getZ(), 0, 0.01, 0);
            }
        }
    }

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
}
