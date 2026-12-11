package com.abyssalrealm.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.joml.Vector3f;

public class AbyssalBrazierBlock extends Block {
    private static final VoxelShape SHAPE = Block.createCuboidShape(1.5, 0.0, 1.5, 14.5, 12.0, 14.5);

    private static final DustParticleEffect VIOLET_FLAME = new DustParticleEffect(new Vector3f(0.62F, 0.22F, 1.0F), 1.05F);
    private static final DustParticleEffect BLUE_FLAME = new DustParticleEffect(new Vector3f(0.18F, 0.62F, 1.0F), 0.95F);
    private static final DustParticleEffect VOID_BLACK_FLAME = new DustParticleEffect(new Vector3f(0.06F, 0.03F, 0.12F), 1.15F);

    public AbyssalBrazierBlock(Settings settings) {
        super(settings);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        double cx = pos.getX() + 0.5;
        double cy = pos.getY() + 0.85;
        double cz = pos.getZ() + 0.5;

        // Ambient mystical fire crackle
        if (random.nextInt(12) == 0) {
            world.playSound(
                    cx, cy, cz,
                    SoundEvents.BLOCK_CAMPFIRE_CRACKLE,
                    SoundCategory.BLOCKS,
                    0.35F + random.nextFloat() * 0.25F,
                    0.75F + random.nextFloat() * 0.25F,
                    false
            );
        }

        // Core electric-blue soul flame rising from center
        if (random.nextFloat() < 0.75F) {
            world.addParticle(
                    ParticleTypes.SOUL_FIRE_FLAME,
                    cx + (random.nextDouble() - 0.5) * 0.26,
                    cy + random.nextDouble() * 0.25,
                    cz + (random.nextDouble() - 0.5) * 0.26,
                    (random.nextDouble() - 0.5) * 0.015,
                    0.035 + random.nextDouble() * 0.03,
                    (random.nextDouble() - 0.5) * 0.015
            );
        }

        // Violet & Blue glowing flame wisps
        world.addParticle(
                random.nextBoolean() ? VIOLET_FLAME : BLUE_FLAME,
                cx + (random.nextDouble() - 0.5) * 0.36,
                cy + 0.15 + random.nextDouble() * 0.45,
                cz + (random.nextDouble() - 0.5) * 0.36,
                (random.nextDouble() - 0.5) * 0.02,
                0.04 + random.nextDouble() * 0.025,
                (random.nextDouble() - 0.5) * 0.02
        );

        // Obsidian-black void licks & smoke curls around the upper flame
        if (random.nextFloat() < 0.70F) {
            world.addParticle(
                    VOID_BLACK_FLAME,
                    cx + (random.nextDouble() - 0.5) * 0.42,
                    cy + 0.35 + random.nextDouble() * 0.45,
                    cz + (random.nextDouble() - 0.5) * 0.42,
                    (random.nextDouble() - 0.5) * 0.02,
                    0.03 + random.nextDouble() * 0.02,
                    (random.nextDouble() - 0.5) * 0.02
            );
        }

        if (random.nextInt(3) == 0) {
            world.addParticle(
                    ParticleTypes.SMOKE,
                    cx + (random.nextDouble() - 0.5) * 0.30,
                    cy + 0.60 + random.nextDouble() * 0.25,
                    cz + (random.nextDouble() - 0.5) * 0.30,
                    0.0,
                    0.045,
                    0.0
            );
        }

        // Occasional floating violet arcane spark
        if (random.nextInt(4) == 0) {
            world.addParticle(
                    ParticleTypes.REVERSE_PORTAL,
                    cx + (random.nextDouble() - 0.5) * 0.45,
                    cy + 0.25 + random.nextDouble() * 0.55,
                    cz + (random.nextDouble() - 0.5) * 0.45,
                    (random.nextDouble() - 0.5) * 0.03,
                    0.05 + random.nextDouble() * 0.03,
                    (random.nextDouble() - 0.5) * 0.03
            );
        }
    }
}
