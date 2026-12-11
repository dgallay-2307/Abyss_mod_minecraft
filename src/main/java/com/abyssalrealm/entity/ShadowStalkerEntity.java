package com.abyssalrealm.entity;

import com.abyssalrealm.item.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ShadowStalkerEntity extends HostileEntity implements RangedAttackMob {
    public ShadowStalkerEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 35.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.35)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 6.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.2, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 1.0));
        this.goalSelector.add(5, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(6, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    private boolean isProtectedByArchonCrown(LivingEntity target) {
        return target != null
                && target != this.getAttacker()
                && target.getEquippedStack(EquipmentSlot.HEAD).isOf(ModItems.ARCHON_CROWN);
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        if (AbyssalFaction.isAlly(target) || isProtectedByArchonCrown(target)) {
            return false;
        }
        return super.canTarget(target);
    }

    @Override
    public void setTarget(LivingEntity target) {
        if (AbyssalFaction.isAlly(target) || isProtectedByArchonCrown(target)) {
            return;
        }
        super.setTarget(target);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        boolean damaged = super.damage(source, amount);
        if (damaged && !this.getWorld().isClient() && source.getAttacker() instanceof LivingEntity attacker) {
            Vec3d attackerPos = attacker.getPos();
            Vec3d attackerLook = attacker.getRotationVec(1.0F).normalize();
            Vec3d behind = attackerPos.subtract(attackerLook.multiply(2.2));

            this.teleport(behind.x, attackerPos.y, behind.z);
            this.setYaw(attacker.getYaw());
            this.lookAtEntity(attacker, 30.0F, 30.0F);

            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.HOSTILE, 1.0F, 1.2F);
        }
        return damaged;
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean success = super.tryAttack(target);
        if (success && target instanceof LivingEntity living) {
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 40, 0));
            this.getWorld().playSound(null, target.getX(), target.getY(), target.getZ(),
                    SoundEvents.ENTITY_WITHER_SKELETON_HURT, SoundCategory.HOSTILE, 1.0F, 0.8F);
        }
        return success;
    }

    @Override
    public void attack(LivingEntity target, float pullProgress) {
        // Satisfies RangedAttackMob interface for SkeletonEntityModel
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient()) {
            if (this.random.nextInt(2) == 0) {
                double x = this.getX() + (this.random.nextDouble() - 0.5) * 0.7;
                double y = this.getY() + this.random.nextDouble() * 2.0;
                double z = this.getZ() + (this.random.nextDouble() - 0.5) * 0.7;
                this.getWorld().addParticle(ParticleTypes.SMOKE, x, y, z, 0.0, 0.02, 0.0);
            }
        }
    }
}
