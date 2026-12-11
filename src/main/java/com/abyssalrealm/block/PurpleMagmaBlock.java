package com.abyssalrealm.block;

import com.abyssalrealm.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class PurpleMagmaBlock extends Block {
    public PurpleMagmaBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
        if (!entity.bypassesSteppingEffects() && entity instanceof LivingEntity living && !living.isFireImmune()) {
            ItemStack boots = living.getEquippedStack(EquipmentSlot.FEET);
            boolean protectedBoots = boots.isOf(ModItems.ASH_BOOTS) || boots.isOf(ModItems.TITAN_BOOTS);
            if (!protectedBoots) {
                entity.damage(world.getDamageSources().hotFloor(), 2.0F);
                living.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 60, 0));
            }
        }
        super.onSteppedOn(world, pos, state, entity);
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        super.randomDisplayTick(state, world, pos, random);
        if (random.nextInt(4) == 0) {
            double x = pos.getX() + random.nextDouble();
            double y = pos.getY() + 1.02;
            double z = pos.getZ() + random.nextDouble();
            world.addParticle(ParticleTypes.DRAGON_BREATH, x, y, z, 0.0, 0.02, 0.0);
            if (random.nextInt(3) == 0) {
                world.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0, 0.03, 0.0);
            }
        }
    }
}
