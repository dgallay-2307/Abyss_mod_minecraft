package com.abyssalrealm.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ObsidianHoundEntity extends HostileEntity {
    private int chargeCooldown = 0;

    public ObsidianHoundEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.setStepHeight(1.2F);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 26.0)
                .add(EntityAttributes.GENERIC_ARMOR, 4.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.36)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 7.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 28.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new PounceAtTargetGoal(this, 0.5F));
        this.goalSelector.add(3, new MeleeAttackGoal(this, 1.25, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.9));
        this.goalSelector.add(5, new LookAtEntityGoal(this, PlayerEntity.class, 12.0F));
        this.goalSelector.add(6, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this).setGroupRevenge());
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
        if (chargeCooldown > 0) chargeCooldown--;
        LivingEntity target = this.getTarget();
        if (target != null && chargeCooldown <= 0 && this.isOnGround()) {
            double distSq = this.squaredDistanceTo(target);
            if (distSq > 16.0 && distSq < 120.0) {
                chargeCooldown = 70;
                Vec3d dir = target.getPos().subtract(this.getPos()).normalize();
                this.setVelocity(dir.x * 1.15, 0.36, dir.z * 1.15);
                this.velocityModified = true;
                this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                        SoundEvents.ENTITY_WOLF_GROWL, SoundCategory.HOSTILE, 1.0F, 0.65F);
            }
        }
    }
}
