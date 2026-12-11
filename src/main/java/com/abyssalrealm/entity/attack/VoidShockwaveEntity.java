package com.abyssalrealm.entity.attack;

import com.abyssalrealm.entity.ModEntities;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;

public class VoidShockwaveEntity extends Entity {
    public static final int MAX_AGE = 18;

    public VoidShockwaveEntity(EntityType<?> type, World world) {
        super(type, world);
        this.noClip = true;
        this.ignoreCameraFrustum = true;
    }

    public VoidShockwaveEntity(World world, double x, double y, double z) {
        this(ModEntities.VOID_SHOCKWAVE, world);
        this.setPosition(x, y, z);
    }

    @Override
    protected void initDataTracker() {
    }

    @Override
    public void tick() {
        super.tick();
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
