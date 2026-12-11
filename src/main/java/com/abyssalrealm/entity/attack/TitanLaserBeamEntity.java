package com.abyssalrealm.entity.attack;

import com.abyssalrealm.entity.ModEntities;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class TitanLaserBeamEntity extends Entity {
    private static final TrackedData<Float> TARGET_X = DataTracker.registerData(TitanLaserBeamEntity.class, TrackedDataHandlerRegistry.FLOAT);
    private static final TrackedData<Float> TARGET_Y = DataTracker.registerData(TitanLaserBeamEntity.class, TrackedDataHandlerRegistry.FLOAT);
    private static final TrackedData<Float> TARGET_Z = DataTracker.registerData(TitanLaserBeamEntity.class, TrackedDataHandlerRegistry.FLOAT);

    public static final int MAX_AGE = 16;

    public TitanLaserBeamEntity(EntityType<?> type, World world) {
        super(type, world);
        this.noClip = true;
        this.ignoreCameraFrustum = true;
    }

    public TitanLaserBeamEntity(World world, Vec3d start, Vec3d end) {
        this(ModEntities.TITAN_LASER_BEAM, world);
        this.setPosition(start.x, start.y, start.z);
        this.dataTracker.set(TARGET_X, (float) end.x);
        this.dataTracker.set(TARGET_Y, (float) end.y);
        this.dataTracker.set(TARGET_Z, (float) end.z);
    }

    @Override
    protected void initDataTracker() {
        this.dataTracker.startTracking(TARGET_X, 0.0F);
        this.dataTracker.startTracking(TARGET_Y, 0.0F);
        this.dataTracker.startTracking(TARGET_Z, 0.0F);
    }

    public Vec3d getTargetPos() {
        return new Vec3d(
                this.dataTracker.get(TARGET_X),
                this.dataTracker.get(TARGET_Y),
                this.dataTracker.get(TARGET_Z)
        );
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
        this.dataTracker.set(TARGET_X, nbt.getFloat("TargetX"));
        this.dataTracker.set(TARGET_Y, nbt.getFloat("TargetY"));
        this.dataTracker.set(TARGET_Z, nbt.getFloat("TargetZ"));
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putFloat("TargetX", this.dataTracker.get(TARGET_X));
        nbt.putFloat("TargetY", this.dataTracker.get(TARGET_Y));
        nbt.putFloat("TargetZ", this.dataTracker.get(TARGET_Z));
    }
}
