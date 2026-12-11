package com.abyssalrealm.entity;

import com.abyssalrealm.block.HorizontalDecorBlock;
import com.abyssalrealm.block.SittableDecorBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ThroneSeatEntity extends Entity {
    private BlockPos seatPos;

    public ThroneSeatEntity(EntityType<?> type, World world) {
        super(type, world);
        this.noClip = true;
        this.setNoGravity(true);
        this.setInvisible(true);
        this.setInvulnerable(true);
    }

    public void setSeatPos(BlockPos pos) {
        this.seatPos = pos.toImmutable();
    }

    @Override
    protected void initDataTracker() {
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.getWorld().isClient) {
            BlockPos checkPos = this.seatPos != null ? this.seatPos : this.getBlockPos();
            BlockState state = this.getWorld().getBlockState(checkPos);
            if (!this.hasPassengers() || !(state.getBlock() instanceof SittableDecorBlock)) {
                this.discard();
            }
        }
    }

    @Override
    public double getMountedHeightOffset() {
        return 0.0D;
    }

    @Override
    public Vec3d updatePassengerForDismount(LivingEntity passenger) {
        BlockPos basePos = this.seatPos != null ? this.seatPos : this.getBlockPos();
        BlockState state = this.getWorld().getBlockState(basePos);
        Direction facing = state.contains(HorizontalDecorBlock.FACING)
                ? state.get(HorizontalDecorBlock.FACING)
                : Direction.fromRotation(this.getYaw());

        // Prefer dismounting cleanly in front of the throne
        BlockPos frontPos = basePos.offset(facing);
        if (this.getWorld().getBlockState(frontPos).getCollisionShape(this.getWorld(), frontPos).isEmpty()
                && this.getWorld().getBlockState(frontPos.up()).getCollisionShape(this.getWorld(), frontPos.up()).isEmpty()) {
            return new Vec3d(frontPos.getX() + 0.5, frontPos.getY() + 0.05, frontPos.getZ() + 0.5);
        }

        // Fallback: stand directly on top of the throne block
        return new Vec3d(basePos.getX() + 0.5, basePos.getY() + 1.0, basePos.getZ() + 0.5);
    }

    @Override
    protected boolean canStartRiding(Entity entity) {
        return false;
    }

    @Override
    public boolean isAttackable() {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean shouldSave() {
        return false;
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        if (nbt.contains("SeatX")) {
            this.seatPos = new BlockPos(nbt.getInt("SeatX"), nbt.getInt("SeatY"), nbt.getInt("SeatZ"));
        }
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        if (this.seatPos != null) {
            nbt.putInt("SeatX", this.seatPos.getX());
            nbt.putInt("SeatY", this.seatPos.getY());
            nbt.putInt("SeatZ", this.seatPos.getZ());
        }
    }

    @Override
    public Packet<ClientPlayPacketListener> createSpawnPacket() {
        return new EntitySpawnS2CPacket(this);
    }
}
