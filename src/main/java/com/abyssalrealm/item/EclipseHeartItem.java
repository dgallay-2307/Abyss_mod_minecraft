package com.abyssalrealm.item;

import com.abyssalrealm.block.AbyssalPortalBlock;
import com.abyssalrealm.block.ModBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class EclipseHeartItem extends Item {
    private static final int MIN_WIDTH = 2;
    private static final int MAX_WIDTH = 21;
    private static final int MIN_HEIGHT = 3;
    private static final int MAX_HEIGHT = 21;

    public EclipseHeartItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }

    private static boolean isFrameBlock(BlockState state) {
        return state.isOf(Blocks.DEEPSLATE_BRICKS) || state.isOf(ModBlocks.CITADEL_STONE);
    }

    private static boolean isEmptyInside(BlockState state) {
        return state.isAir() || state.isOf(ModBlocks.ABYSSAL_PORTAL);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos clickedPos = context.getBlockPos();
        Direction side = context.getSide();
        BlockPos targetPos = clickedPos.offset(side);

        BlockState clickedState = world.getBlockState(clickedPos);
        if (!isFrameBlock(clickedState)) {
            return super.useOnBlock(context);
        }

        // First try the exact face clicked inside the portal frame
        if (isEmptyInside(world.getBlockState(targetPos)) && tryLightPortal(world, targetPos)) {
            playActivationEffects(world, targetPos);
            return ActionResult.SUCCESS;
        }

        // Fallback: check other adjacent air blocks next to the clicked frame block
        for (Direction dir : Direction.values()) {
            BlockPos p = clickedPos.offset(dir);
            if (!p.equals(targetPos) && isEmptyInside(world.getBlockState(p)) && tryLightPortal(world, p)) {
                playActivationEffects(world, p);
                return ActionResult.SUCCESS;
            }
        }

        return ActionResult.PASS;
    }

    private boolean tryLightPortal(World world, BlockPos startPos) {
        PortalFrame frameX = detectFrame(world, startPos, Direction.Axis.X);
        if (frameX != null) {
            fillFrame(world, frameX);
            return true;
        }
        PortalFrame frameZ = detectFrame(world, startPos, Direction.Axis.Z);
        if (frameZ != null) {
            fillFrame(world, frameZ);
            return true;
        }
        return false;
    }

    private static class PortalFrame {
        final BlockPos bottomLeft;
        final Direction.Axis axis;
        final Direction rightDir;
        final int width;
        final int height;

        PortalFrame(BlockPos bottomLeft, Direction.Axis axis, Direction rightDir, int width, int height) {
            this.bottomLeft = bottomLeft;
            this.axis = axis;
            this.rightDir = rightDir;
            this.width = width;
            this.height = height;
        }
    }

    private PortalFrame detectFrame(World world, BlockPos startPos, Direction.Axis axis) {
        Direction leftDir = (axis == Direction.Axis.X) ? Direction.WEST : Direction.NORTH;
        Direction rightDir = leftDir.getOpposite();

        // 1. Walk down to find bottom of interior
        BlockPos bottom = startPos;
        int downSteps = 0;
        while (downSteps < MAX_HEIGHT && isEmptyInside(world.getBlockState(bottom.down()))) {
            bottom = bottom.down();
            downSteps++;
        }
        if (!isFrameBlock(world.getBlockState(bottom.down()))) {
            return null;
        }

        // 2. Walk left along axis to find bottom-left interior corner
        BlockPos bottomLeft = bottom;
        int leftSteps = 0;
        while (leftSteps < MAX_WIDTH && isEmptyInside(world.getBlockState(bottomLeft.offset(leftDir)))) {
            bottomLeft = bottomLeft.offset(leftDir);
            leftSteps++;
        }
        if (!isFrameBlock(world.getBlockState(bottomLeft.offset(leftDir)))) {
            return null;
        }

        // 3. Measure interior width walking right, checking bottom frame blocks
        int width = 0;
        while (width < MAX_WIDTH) {
            BlockPos col = bottomLeft.offset(rightDir, width);
            if (!isEmptyInside(world.getBlockState(col))) {
                break;
            }
            if (!isFrameBlock(world.getBlockState(col.down()))) {
                return null;
            }
            width++;
        }
        if (width < MIN_WIDTH || !isFrameBlock(world.getBlockState(bottomLeft.offset(rightDir, width)))) {
            return null;
        }

        // 4. Measure interior height walking up, verifying left & right pillars and empty interior
        int height = 0;
        while (height < MAX_HEIGHT) {
            BlockPos rowLeft = bottomLeft.up(height);
            // Check if this row is the top cap frame
            boolean allFrameTop = true;
            for (int w = 0; w < width; w++) {
                if (!isFrameBlock(world.getBlockState(rowLeft.offset(rightDir, w)))) {
                    allFrameTop = false;
                    break;
                }
            }
            if (allFrameTop) {
                break;
            }

            // Otherwise, side pillars must be frame blocks and all interior blocks empty
            if (!isFrameBlock(world.getBlockState(rowLeft.offset(leftDir)))
                    || !isFrameBlock(world.getBlockState(rowLeft.offset(rightDir, width)))) {
                return null;
            }
            for (int w = 0; w < width; w++) {
                if (!isEmptyInside(world.getBlockState(rowLeft.offset(rightDir, w)))) {
                    return null;
                }
            }
            height++;
        }

        if (height < MIN_HEIGHT) {
            return null;
        }

        // Verify top cap row is fully closed by frame blocks
        BlockPos topRow = bottomLeft.up(height);
        for (int w = 0; w < width; w++) {
            if (!isFrameBlock(world.getBlockState(topRow.offset(rightDir, w)))) {
                return null;
            }
        }

        return new PortalFrame(bottomLeft, axis, rightDir, width, height);
    }

    private void fillFrame(World world, PortalFrame frame) {
        if (world.isClient()) return;
        BlockState portalState = ModBlocks.ABYSSAL_PORTAL.getDefaultState().with(AbyssalPortalBlock.AXIS, frame.axis);
        for (int y = 0; y < frame.height; y++) {
            for (int w = 0; w < frame.width; w++) {
                BlockPos p = frame.bottomLeft.offset(frame.rightDir, w).up(y);
                world.setBlockState(p, portalState, 3);
            }
        }
    }

    private void playActivationEffects(World world, BlockPos pos) {
        world.playSound(null, pos, SoundEvents.BLOCK_END_PORTAL_SPAWN, SoundCategory.BLOCKS, 1.0F, 0.9F);
        world.playSound(null, pos, SoundEvents.ITEM_FLINTANDSTEEL_USE, SoundCategory.BLOCKS, 1.0F, 1.0F);

        if (world instanceof ServerWorld serverWorld) {
            serverWorld.spawnParticles(ParticleTypes.DRAGON_BREATH, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                    50, 0.5, 1.0, 0.5, 0.1);
            serverWorld.spawnParticles(ParticleTypes.PORTAL, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                    80, 0.8, 1.2, 0.8, 0.5);
        }
    }
}
