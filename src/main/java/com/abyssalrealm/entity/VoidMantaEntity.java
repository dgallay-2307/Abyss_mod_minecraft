package com.abyssalrealm.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class VoidMantaEntity extends PathAwareEntity {
    private double glideAngle = 0.0;
    private double targetY = 82.0;
    private int turnTimer = 0;

    public VoidMantaEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
        this.setNoGravity(true);
        this.glideAngle = this.random.nextDouble() * Math.PI * 2.0;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 26.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.28)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.35);
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        if (!this.getWorld().isClient()) {
            if (--turnTimer <= 0) {
                turnTimer = 60 + this.random.nextInt(80);
                glideAngle += (this.random.nextDouble() - 0.5) * 1.4;
                targetY = 68.0 + this.random.nextDouble() * 38.0;
            }
            if (this.horizontalCollision) {
                glideAngle += Math.PI * 0.75;
            }
            double speed = 0.22;
            double vx = Math.cos(glideAngle) * speed;
            double vz = Math.sin(glideAngle) * speed;
            double vy = Math.max(-0.08, Math.min(0.08, (targetY - this.getY()) * 0.03));
            this.setVelocity(this.getVelocity().lerp(new Vec3d(vx, vy, vz), 0.1));
            this.velocityModified = true;

            float yaw = (float) (Math.atan2(-vx, vz) * (180.0 / Math.PI));
            this.setYaw(yaw);
            this.bodyYaw = yaw;
            this.headYaw = yaw;
        } else if (this.random.nextInt(4) == 0) {
            this.getWorld().addParticle(ParticleTypes.PORTAL,
                    this.getX() + (this.random.nextDouble() - 0.5) * 1.6,
                    this.getY() + 0.2,
                    this.getZ() + (this.random.nextDouble() - 0.5) * 1.6,
                    0, -0.02, 0);
        }
    }

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
}
