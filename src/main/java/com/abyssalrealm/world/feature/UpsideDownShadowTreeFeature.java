package com.abyssalrealm.world.feature;

import com.abyssalrealm.block.ModBlocks;
import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.PillarBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Generates an inverted Shadow Wood tree growing downward from a cavern ceiling:
 * - Shadow Wood Log trunk extending downward (4-7 blocks)
 * - Inverted glowing Bioluminescent Leaves canopy at the bottom of the trunk
 * - Delicate Hanging Spore Vines draping below the canopy edges
 */
public class UpsideDownShadowTreeFeature extends Feature<DefaultFeatureConfig> {
    public UpsideDownShadowTreeFeature(Codec<DefaultFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();

        // Anchor block directly above origin must be solid ceiling ground
        BlockState ceiling = world.getBlockState(origin.up());
        if (!ceiling.isOf(ModBlocks.LUMINOUS_MOSS_BLOCK)
                && !ceiling.isOf(ModBlocks.MIDNIGHT_GRASS_BLOCK)
                && !ceiling.isOf(ModBlocks.VOID_ROCK)
                && !ceiling.isOf(ModBlocks.VOID_COBBLESTONE)) {
            return false;
        }

        int trunkHeight = 4 + random.nextInt(4); // 4..7 blocks downward

        // Verify clear open cavern air below for trunk + hanging canopy
        for (int dy = 0; dy <= trunkHeight + 3; dy++) {
            if (!world.getBlockState(origin.down(dy)).isAir()) {
                return false;
            }
        }

        BlockState logState = ModBlocks.SHADOW_WOOD_LOG.getDefaultState().with(PillarBlock.AXIS, Direction.Axis.Y);
        BlockState leavesState = ModBlocks.BIOLUMINESCENT_LEAVES.getDefaultState()
                .with(LeavesBlock.PERSISTENT, true)
                .with(LeavesBlock.DISTANCE, 1);
        BlockState vineState = ModBlocks.HANGING_SPORE_VINES.getDefaultState();

        // 1. Place inverted trunk going downward
        for (int dy = 0; dy < trunkHeight; dy++) {
            world.setBlockState(origin.down(dy), logState, 2);
        }

        // Anchor root patch of luminous moss around trunk base on ceiling
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                BlockPos roofPos = origin.add(dx, 1, dz);
                BlockState s = world.getBlockState(roofPos);
                if (s.isOf(ModBlocks.VOID_ROCK) || s.isOf(ModBlocks.VOID_COBBLESTONE)) {
                    world.setBlockState(roofPos, ModBlocks.LUMINOUS_MOSS_BLOCK.getDefaultState(), 2);
                }
            }
        }

        // 2. Inverted glowing canopy centered around bottom of trunk
        BlockPos tip = origin.down(trunkHeight - 1);

        // Wide upper-canopy layers (tip + 2 and tip + 1, radius 2)
        for (int layer = 1; layer <= 2; layer++) {
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    if (Math.abs(dx) == 2 && Math.abs(dz) == 2 && random.nextBoolean()) continue;
                    BlockPos lp = tip.add(dx, layer, dz);
                    if (world.getBlockState(lp).isAir()) {
                        world.setBlockState(lp, leavesState, 2);
                    }
                }
            }
        }

        // Mid-tip canopy layer (at tip Y, radius 1)
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                BlockPos lp = tip.add(dx, 0, dz);
                if (world.getBlockState(lp).isAir()) {
                    world.setBlockState(lp, leavesState, 2);
                }
            }
        }

        // Bottom glowing crown cap (tip - 1, plus shape)
        int[][] crownOffsets = {{0, 0}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] off : crownOffsets) {
            BlockPos lp = tip.add(off[0], -1, off[1]);
            if (world.getBlockState(lp).isAir()) {
                world.setBlockState(lp, leavesState, 2);
            }
        }

        // 3. Drape glowing spore vines underneath canopy edges
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                if (random.nextInt(5) != 0) continue;
                BlockPos check = tip.add(dx, 1, dz);
                if (world.getBlockState(check).isOf(ModBlocks.BIOLUMINESCENT_LEAVES) && world.getBlockState(check.down()).isAir()) {
                    int vineLen = 1 + random.nextInt(3);
                    for (int v = 1; v <= vineLen; v++) {
                        BlockPos vp = check.down(v);
                        if (!world.getBlockState(vp).isAir()) break;
                        world.setBlockState(vp, vineState, 2);
                    }
                }
            }
        }

        return true;
    }
}
