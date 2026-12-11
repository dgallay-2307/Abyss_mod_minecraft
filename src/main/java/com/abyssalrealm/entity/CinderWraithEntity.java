package com.abyssalrealm.entity;

import com.abyssalrealm.entity.attack.MagmaGlobEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class CinderWraithEntity extends HostileEntity implements RangedAttackMob {
    public CinderWraithEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.setNoGravity(true);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 28.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.28)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.34)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 26.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new ProjectileAttackGoal(this, 1.0, 42, 16.0F));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 16.0F));
        this.goalSelector.add(3, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public boolean isFireImmune() {
        return true;
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        return !AbyssalFaction.isAlly(target) && super.canTarget(target);
    }

    @Override
    public void setTarget(LivingEntity target) {
        if (AbyssalFaction.isAlly(target)) return;
        super.setTarget(target);
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        Vec3d vel = this.getVelocity();
        if (!this.isOnGround() && vel.y < 0.0) {
            this.setVelocity(vel.multiply(1.0, 0.55, 1.0));
        }
        if (this.getWorld().isClient() && this.random.nextInt(2) == 0) {
            this.getWorld().addParticle(ParticleTypes.ASH,
                    this.getX() + (this.random.nextDouble() - 0.5) * 0.8,
                    this.getY() + this.random.nextDouble() * 1.6,
                    this.getZ() + (this.random.nextDouble() - 0.5) * 0.8, 0, 0.02, 0);
        }
    }

    @Override
    public void attack(LivingEntity target, float pullProgress) {
        MagmaGlobEntity glob = new MagmaGlobEntity(this.getWorld(), this);
        double dx = target.getX() - this.getX();
        double dy = target.getBodyY(0.5) - glob.getY();
        double dz = target.getZ() - this.getZ();
        glob.setVelocity(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.09, dz, 1.5F, 1.5F);
        this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.ENTITY_GHAST_SHOOT, SoundCategory.HOSTILE, 0.8F, 1.3F);
        this.getWorld().spawnEntity(glob);
    }

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
}
