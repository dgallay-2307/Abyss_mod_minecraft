package com.abyssalrealm.entity.attack;

import com.abyssalrealm.entity.AbyssalFaction;
import com.abyssalrealm.entity.ModEntities;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.thrown.ThrownEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.World;

public class MagmaGlobEntity extends ThrownEntity {
    public MagmaGlobEntity(EntityType<? extends ThrownEntity> type, World world) {
        super(type, world);
    }

    public MagmaGlobEntity(World world, LivingEntity owner) {
        super(ModEntities.MAGMA_GLOB, owner, world);
    }

    @Override
    protected void initDataTracker() {}

    @Override
    protected void onEntityHit(EntityHitResult hit) {
        super.onEntityHit(hit);
        if (!this.getWorld().isClient()) {
            if (hit.getEntity() instanceof LivingEntity target && !AbyssalFaction.isAlly(target)) {
                target.damage(this.getWorld().getDamageSources().thrown(this, this.getOwner()), 6.0F);
                target.setOnFireFor(3);
                target.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 80, 0));
            }
            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.BLOCK_LAVA_POP, SoundCategory.HOSTILE, 1.0F, 0.9F);
            this.discard();
        }
    }

    @Override
    protected void onBlockHit(BlockHitResult hit) {
        super.onBlockHit(hit);
        if (!this.getWorld().isClient()) {
            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.BLOCK_LAVA_EXTINGUISH, SoundCategory.HOSTILE, 0.7F, 1.2F);
            this.discard();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient()) {
            this.getWorld().addParticle(ParticleTypes.FLAME, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
            this.getWorld().addParticle(ParticleTypes.DRAGON_BREATH, this.getX(), this.getY(), this.getZ(), 0, 0.01, 0);
        }
        if (!this.getWorld().isClient() && this.age > 100) {
            this.discard();
        }
    }
}
