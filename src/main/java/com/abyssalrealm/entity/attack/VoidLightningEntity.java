package com.abyssalrealm.entity.attack;

import com.abyssalrealm.entity.AbyssalFaction;
import com.abyssalrealm.entity.ModEntities;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class VoidLightningEntity extends Entity {
    public static final int MAX_AGE = 12;

    @Nullable
    private LivingEntity owner;
    private boolean struck = false;

    public VoidLightningEntity(EntityType<?> type, World world) {
        super(type, world);
        this.noClip = true;
        this.ignoreCameraFrustum = true;
    }

    public VoidLightningEntity(World world, double x, double y, double z, @Nullable LivingEntity owner) {
        this(ModEntities.VOID_LIGHTNING, world);
        this.setPosition(x, y, z);
        this.owner = owner;
    }

    @Override
    protected void initDataTracker() {
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.getWorld().isClient() && !struck) {
            struck = true;
            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, SoundCategory.HOSTILE, 2.0F, 1.15F);
            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.ENTITY_LIGHTNING_BOLT_IMPACT, SoundCategory.HOSTILE, 1.5F, 0.9F);

            Box hitBox = this.getBoundingBox().expand(2.6, 4.0, 2.6);
            List<LivingEntity> targets = this.getWorld().getNonSpectatingEntities(LivingEntity.class, hitBox);
            for (LivingEntity target : targets) {
                if (target != this.owner && !AbyssalFaction.isAlly(target)) {
                    target.damage(this.getWorld().getDamageSources().lightningBolt(), 10.0F);
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 60, 0));
                }
            }
        }

        if (this.getWorld().isClient() && this.age <= 6) {
            for (int i = 0; i < 6; i++) {
                this.getWorld().addParticle(ParticleTypes.DRAGON_BREATH,
                        this.getX() + (this.random.nextDouble() - 0.5) * 2.0,
                        this.getY() + this.random.nextDouble() * 3.0,
                        this.getZ() + (this.random.nextDouble() - 0.5) * 2.0,
                        (this.random.nextDouble() - 0.5) * 0.25,
                        0.15,
                        (this.random.nextDouble() - 0.5) * 0.25);
            }
        }

        if (!this.getWorld().isClient() && this.age >= MAX_AGE) {
            this.discard();
        }
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
    }
}
