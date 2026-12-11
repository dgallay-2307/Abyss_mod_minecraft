package com.abyssalrealm.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class AbyssalFireflyEntity extends PathAwareEntity {
    private Vec3d targetVel = Vec3d.ZERO;
    private int timer = 0;

    public AbyssalFireflyEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
        this.setNoGravity(true);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 6.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.35);
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        if (!this.getWorld().isClient()) {
            if (--timer <= 0) {
                timer = 20 + this.random.nextInt(30);
                double dx = (this.random.nextDouble() - 0.5) * 0.22;
                double dy = (this.random.nextDouble() - 0.48) * 0.14;
                double dz = (this.random.nextDouble() - 0.5) * 0.22;
                targetVel = new Vec3d(dx, dy, dz);
            }
            this.setVelocity(this.getVelocity().lerp(targetVel, 0.18));
            this.velocityModified = true;
            if (targetVel.horizontalLengthSquared() > 0.0004) {
                this.setYaw((float) (Math.atan2(-targetVel.x, targetVel.z) * (180.0 / Math.PI)));
                this.bodyYaw = this.getYaw();
            }
        } else if (this.random.nextInt(4) == 0) {
            this.getWorld().addParticle(ParticleTypes.GLOW, this.getX(), this.getY() + 0.2, this.getZ(), 0, 0, 0);
        }
    }

    @Override
    protected void dropEquipment(DamageSource source, int lootingMultiplier, boolean allowDrops) {
        super.dropEquipment(source, lootingMultiplier, allowDrops);
        this.dropStack(new ItemStack(Items.GLOWSTONE_DUST, 1 + this.random.nextInt(2)));
    }

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
}
