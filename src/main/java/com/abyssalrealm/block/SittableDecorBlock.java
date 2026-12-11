package com.abyssalrealm.block;

import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.entity.ThroneSeatEntity;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;

import java.util.List;

public class SittableDecorBlock extends HorizontalDecorBlock {
    private final double seatYOffset;
    private final double forwardOffset;

    public SittableDecorBlock(Settings settings, VoxelShape shape, double seatYOffset, double forwardOffset) {
        super(settings, shape);
        this.seatYOffset = seatYOffset;
        this.forwardOffset = forwardOffset;
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (hand != Hand.MAIN_HAND || player.isSneaking() || player.hasVehicle()) {
            return ActionResult.PASS;
        }

        if (!world.isClient) {
            // Check if someone is already sitting on this block
            List<ThroneSeatEntity> existing = world.getEntitiesByClass(
                    ThroneSeatEntity.class,
                    new Box(pos).expand(0.1),
                    seat -> seat.isAlive() && seat.hasPassengers()
            );
            if (!existing.isEmpty()) {
                return ActionResult.CONSUME;
            }

            Direction facing = state.get(FACING);
            double sx = pos.getX() + 0.5 + facing.getOffsetX() * this.forwardOffset;
            double sy = pos.getY() + this.seatYOffset;
            double sz = pos.getZ() + 0.5 + facing.getOffsetZ() * this.forwardOffset;

            ThroneSeatEntity seat = new ThroneSeatEntity(ModEntities.THRONE_SEAT, world);
            seat.setSeatPos(pos);
            seat.refreshPositionAndAngles(sx, sy, sz, facing.asRotation(), 0.0F);
            world.spawnEntity(seat);

            player.setYaw(facing.asRotation());
            player.setHeadYaw(facing.asRotation());
            player.startRiding(seat, true);

            world.playSound(null, pos, SoundEvents.BLOCK_WOOL_PLACE, SoundCategory.BLOCKS, 0.35F, 0.85F);
        }

        return ActionResult.success(world.isClient);
    }

    @Override
    public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
        if (!state.isOf(newState.getBlock()) && !world.isClient) {
            List<ThroneSeatEntity> seats = world.getEntitiesByClass(
                    ThroneSeatEntity.class,
                    new Box(pos).expand(0.2),
                    seat -> true
            );
            for (ThroneSeatEntity seat : seats) {
                seat.removeAllPassengers();
                seat.discard();
            }
        }
        super.onStateReplaced(state, world, pos, newState, moved);
    }
}
