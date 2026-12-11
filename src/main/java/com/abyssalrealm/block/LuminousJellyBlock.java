package com.abyssalrealm.block;

import net.minecraft.block.BlockState;
import net.minecraft.block.TransparentBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class LuminousJellyBlock extends TransparentBlock {
    public LuminousJellyBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
        if (entity.bypassesLandingEffects()) {
            super.onLandedUpon(world, state, pos, entity, fallDistance);
        } else {
            entity.handleFallDamage(fallDistance, 0.0F, world.getDamageSources().fall());
        }
    }

    @Override
    public void onEntityLand(BlockView world, Entity entity) {
        if (entity.bypassesLandingEffects()) {
            super.onEntityLand(world, entity);
        } else {
            Vec3d vel = entity.getVelocity();
            if (vel.y < 0.0) {
                double factor = entity instanceof LivingEntity ? 1.05 : 0.85;
                entity.setVelocity(vel.x, -vel.y * factor, vel.z);
            }
        }
    }

    @Override
    public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
        double absY = Math.abs(entity.getVelocity().y);
        if (absY < 0.1 && !entity.bypassesSteppingEffects()) {
            double slow = 0.4 + absY * 0.2;
            entity.setVelocity(entity.getVelocity().multiply(slow, 1.0, slow));
        }
        super.onSteppedOn(world, pos, state, entity);
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        if (random.nextInt(5) == 0) {
            world.addParticle(
                    ParticleTypes.GLOW,
                    pos.getX() + random.nextDouble(),
                    pos.getY() + 1.05,
                    pos.getZ() + random.nextDouble(),
                    0.0, 0.02, 0.0
            );
        }
    }
}
