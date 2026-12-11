package com.abyssalrealm.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

import java.util.List;

public class SporeLurkerEntity extends HostileEntity {
    private int burstCooldown = 0;

    public SporeLurkerEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 24.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.28)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 5.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 20.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new PounceAtTargetGoal(this, 0.42F));
        this.goalSelector.add(3, new MeleeAttackGoal(this, 1.15, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.75));
        this.goalSelector.add(5, new LookAtEntityGoal(this, PlayerEntity.class, 10.0F));
        this.goalSelector.add(6, new LookAroundGoal(this));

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
    public void mobTick() {
        super.mobTick();
        if (burstCooldown > 0) burstCooldown--;
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean ok = super.tryAttack(target);
        if (ok && burstCooldown <= 0 && !this.getWorld().isClient()) {
            burstCooldown = 100;
            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.ENTITY_PUFFER_FISH_BLOW_UP, SoundCategory.HOSTILE, 1.0F, 0.7F);
            if (this.getWorld() instanceof ServerWorld sw) {
                sw.spawnParticles(ParticleTypes.SPORE_BLOSSOM_AIR, this.getX(), this.getY() + 0.6, this.getZ(), 40, 2.0, 0.8, 2.0, 0.05);
                sw.spawnParticles(ParticleTypes.GLOW, this.getX(), this.getY() + 0.6, this.getZ(), 20, 1.8, 0.6, 1.8, 0.04);
            }
            Box box = this.getBoundingBox().expand(3.5);
            List<LivingEntity> victims = this.getWorld().getNonSpectatingEntities(LivingEntity.class, box);
            for (LivingEntity v : victims) {
                if (!AbyssalFaction.isAlly(v)) {
                    v.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 120, 0));
                    v.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 120, 0));
                }
            }
        }
        return ok;
    }
}
