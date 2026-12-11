package com.abyssalrealm.entity.attack;

import com.abyssalrealm.entity.AbyssalFaction;
import com.abyssalrealm.entity.ModEntities;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CrystalSpikeEntity extends Entity {
    private static final TrackedData<Integer> WARMUP = DataTracker.registerData(CrystalSpikeEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> LIFE_TICKS = DataTracker.registerData(CrystalSpikeEntity.class, TrackedDataHandlerRegistry.INTEGER);

    public static final int MAX_ACTIVE_TICKS = 22;

    @Nullable
    private LivingEntity owner;
    private boolean dealtDamage = false;

    public CrystalSpikeEntity(EntityType<?> type, World world) {
        super(type, world);
        this.noClip = true;
    }

    public CrystalSpikeEntity(World world, double x, double y, double z, float yaw, int warmup, @Nullable LivingEntity owner) {
        this(ModEntities.CRYSTAL_SPIKE, world);
        this.setPosition(x, y, z);
        this.setYaw(yaw);
        this.owner = owner;
        this.dataTracker.set(WARMUP, warmup);
        this.dataTracker.set(LIFE_TICKS, 0);
    }

    @Override
    protected void initDataTracker() {
        this.dataTracker.startTracking(WARMUP, 0);
        this.dataTracker.startTracking(LIFE_TICKS, 0);
    }

    public int getWarmup() {
        return this.dataTracker.get(WARMUP);
    }

    public int getLifeTicks() {
        return this.dataTracker.get(LIFE_TICKS);
    }

    public float getEruptionProgress(float tickDelta) {
        int life = getLifeTicks();
        if (life <= 0) return 0.0F;
        float t = life + tickDelta;
        if (t < 4.0F) {
            return t / 4.0F;
        } else if (t < 16.0F) {
            return 1.0F;
        } else {
            return Math.max(0.0F, 1.0F - (t - 16.0F) / 6.0F);
        }
    }

    @Override
    public void tick() {
        super.tick();
        int warmup = this.dataTracker.get(WARMUP);
        if (warmup > 0) {
            this.dataTracker.set(WARMUP, warmup - 1);
            if (this.getWorld().isClient()) {
                this.getWorld().addParticle(ParticleTypes.PORTAL,
                        this.getX() + (this.random.nextDouble() - 0.5) * 0.6,
                        this.getY() + 0.1,
                        this.getZ() + (this.random.nextDouble() - 0.5) * 0.6,
                        0.0, 0.08, 0.0);
            }
            return;
        }

        int life = this.dataTracker.get(LIFE_TICKS) + 1;
        this.dataTracker.set(LIFE_TICKS, life);

        if (life == 2 && !this.getWorld().isClient() && !dealtDamage) {
            dealtDamage = true;
            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.BLOCK_AMETHYST_CLUSTER_BREAK, SoundCategory.HOSTILE, 1.1F, 0.85F);
            Box hitBox = this.getBoundingBox().expand(0.65, 1.4, 0.65);
            List<LivingEntity> targets = this.getWorld().getNonSpectatingEntities(LivingEntity.class, hitBox);
            for (LivingEntity target : targets) {
                boolean friendlyFire = !(this.owner instanceof PlayerEntity) && AbyssalFaction.isAlly(target);
                if (target != this.owner && !friendlyFire) {
                    if (this.owner instanceof PlayerEntity playerOwner) {
                        target.damage(this.getWorld().getDamageSources().playerAttack(playerOwner), 12.0F);
                    } else if (this.owner != null) {
                        target.damage(this.getWorld().getDamageSources().mobAttack(this.owner), 9.0F);
                    } else {
                        target.damage(this.getWorld().getDamageSources().magic(), 9.0F);
                    }
                    target.addVelocity(0.0, 0.55, 0.0);
                    target.velocityModified = true;
                }
            }
        }

        if (this.getWorld().isClient() && life <= 6) {
            for (int i = 0; i < 3; i++) {
                this.getWorld().addParticle(ParticleTypes.DRAGON_BREATH,
                        this.getX() + (this.random.nextDouble() - 0.5) * 0.8,
                        this.getY() + this.random.nextDouble() * 1.4,
                        this.getZ() + (this.random.nextDouble() - 0.5) * 0.8,
                        0.0, 0.12, 0.0);
            }
        }

        if (!this.getWorld().isClient() && life >= MAX_ACTIVE_TICKS) {
            this.discard();
        }
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        this.dataTracker.set(WARMUP, nbt.getInt("Warmup"));
        this.dataTracker.set(LIFE_TICKS, nbt.getInt("LifeTicks"));
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putInt("Warmup", this.dataTracker.get(WARMUP));
        nbt.putInt("LifeTicks", this.dataTracker.get(LIFE_TICKS));
    }
}
