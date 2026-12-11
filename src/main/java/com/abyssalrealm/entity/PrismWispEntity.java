package com.abyssalrealm.entity;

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
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public class PrismWispEntity extends HostileEntity implements RangedAttackMob {
    private int supportTimer = 0;

    public PrismWispEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.setNoGravity(true);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 20.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.30)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.36)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 26.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new ProjectileAttackGoal(this, 1.1, 35, 18.0F));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 16.0F));
        this.goalSelector.add(3, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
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
    protected void mobTick() {
        super.mobTick();
        // Support mechanic: periodically heals/recharges nearby Crystal Sentinels & Abyssal allies!
        if (++supportTimer >= 80 && !this.getWorld().isClient()) {
            supportTimer = 0;
            Box box = this.getBoundingBox().expand(10.0);
            List<LivingEntity> allies = this.getWorld().getNonSpectatingEntities(LivingEntity.class, box);
            for (LivingEntity ally : allies) {
                if (ally != this && AbyssalFaction.isAlly(ally) && ally.getHealth() < ally.getMaxHealth()) {
                    ally.heal(4.0F);
                    if (this.getWorld() instanceof ServerWorld sw) {
                        Vec3d start = this.getEyePos();
                        Vec3d end = ally.getEyePos();
                        for (int i = 0; i <= 8; i++) {
                            Vec3d p = start.lerp(end, i / 8.0);
                            sw.spawnParticles(ParticleTypes.GLOW, p.x, p.y, p.z, 1, 0, 0, 0, 0);
                        }
                    }
                    this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                            SoundEvents.BLOCK_AMETHYST_BLOCK_RESONATE, SoundCategory.HOSTILE, 0.8F, 1.5F);
                    break;
                }
            }
        }
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        Vec3d vel = this.getVelocity();
        if (!this.isOnGround() && vel.y < 0.0) {
            this.setVelocity(vel.multiply(1.0, 0.55, 1.0));
        }
    }

    @Override
    public void attack(LivingEntity target, float pullProgress) {
        CrystalShardEntity shard = new CrystalShardEntity(this.getWorld(), this);
        double dx = target.getX() - this.getX();
        double dy = target.getBodyY(0.5) - shard.getY();
        double dz = target.getZ() - this.getZ();
        shard.setVelocity(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.08, dz, 1.6F, 1.5F);
        this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.BLOCK_AMETHYST_CLUSTER_PLACE, SoundCategory.HOSTILE, 1.0F, 1.6F);
        this.getWorld().spawnEntity(shard);
    }

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
}
