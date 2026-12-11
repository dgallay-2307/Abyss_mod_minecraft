package com.abyssalrealm.entity.attack;

import com.abyssalrealm.entity.ModEntities;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.world.World;

public class VoidSingularityEntity extends Entity {
    public static final int MAX_AGE = 35;

    public VoidSingularityEntity(EntityType<?> type, World world) {
        super(type, world);
        this.noClip = true;
        this.ignoreCameraFrustum = true;
    }

    public VoidSingularityEntity(World world, double x, double y, double z) {
        this(ModEntities.VOID_SINGULARITY, world);
        this.setPosition(x, y, z);
    }

    @Override
    protected void initDataTracker() {
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient()) {
            for (int i = 0; i < 4; i++) {
                double angle = this.random.nextDouble() * Math.PI * 2.0;
                double dist = 2.0 + this.random.nextDouble() * 2.0;
                double sx = this.getX() + Math.cos(angle) * dist;
                double sy = this.getY() + 0.8 + (this.random.nextDouble() - 0.5) * 1.5;
                double sz = this.getZ() + Math.sin(angle) * dist;
                this.getWorld().addParticle(ParticleTypes.PORTAL, sx, sy, sz,
                        (this.getX() - sx) * 0.25,
                        (this.getY() + 0.8 - sy) * 0.25,
                        (this.getZ() - sz) * 0.25);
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
