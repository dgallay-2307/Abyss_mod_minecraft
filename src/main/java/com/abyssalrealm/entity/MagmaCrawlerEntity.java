package com.abyssalrealm.entity;

import com.abyssalrealm.entity.attack.MagmaGlobEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class MagmaCrawlerEntity extends HostileEntity implements RangedAttackMob {
    public MagmaCrawlerEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 36.0)
                .add(EntityAttributes.GENERIC_ARMOR, 8.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.27)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 7.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new ProjectileAttackGoal(this, 1.0, 50, 14.0F));
        this.goalSelector.add(3, new MeleeAttackGoal(this, 1.1, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.8));
        this.goalSelector.add(5, new LookAtEntityGoal(this, PlayerEntity.class, 12.0F));
        this.goalSelector.add(6, new LookAroundGoal(this));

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
    public void attack(LivingEntity target, float pullProgress) {
        MagmaGlobEntity glob = new MagmaGlobEntity(this.getWorld(), this);
        double dx = target.getX() - this.getX();
        double dy = target.getBodyY(0.5) - glob.getY();
        double dz = target.getZ() - this.getZ();
        glob.setVelocity(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.14, dz, 1.25F, 2.0F);
        this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.ENTITY_BLAZE_SHOOT, SoundCategory.HOSTILE, 1.0F, 0.7F);
        this.getWorld().spawnEntity(glob);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient() && this.random.nextInt(3) == 0) {
            this.getWorld().addParticle(ParticleTypes.SMOKE, this.getX(), this.getY() + 0.15, this.getZ(), 0, 0.02, 0);
            if (this.random.nextInt(3) == 0) {
                this.getWorld().addParticle(ParticleTypes.FLAME, this.getX(), this.getY() + 0.15, this.getZ(), 0, 0.02, 0);
            }
        }
    }
}
