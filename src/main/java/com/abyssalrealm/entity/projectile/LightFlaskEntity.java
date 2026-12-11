package com.abyssalrealm.entity.projectile;

import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.item.ModItems;
import net.minecraft.block.Blocks;
import net.minecraft.block.LightBlock;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

public class LightFlaskEntity extends ThrownItemEntity {
    public LightFlaskEntity(EntityType<? extends ThrownItemEntity> type, World world) {
        super(type, world);
    }

    public LightFlaskEntity(World world, LivingEntity owner) {
        super(ModEntities.LIGHT_FLASK, owner, world);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.LIGHT_FLASK;
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient()) {
            World world = this.getWorld();
            BlockPos placePos = this.getBlockPos();
            if (hitResult instanceof BlockHitResult bhr) {
                placePos = bhr.getBlockPos().offset(bhr.getSide());
            }
            if (world.getBlockState(placePos).isAir()) {
                world.setBlockState(placePos, Blocks.LIGHT.getDefaultState().with(LightBlock.LEVEL_15, 15), 3);
            }

            world.playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.BLOCK_GLASS_BREAK, SoundCategory.PLAYERS, 0.9F, 1.35F);
            world.playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.PLAYERS, 1.1F, 1.5F);

            Box area = this.getBoundingBox().expand(8.0);
            for (PlayerEntity player : world.getNonSpectatingEntities(PlayerEntity.class, area)) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 600, 0, false, false, true));
            }
            for (LivingEntity living : world.getNonSpectatingEntities(LivingEntity.class, this.getBoundingBox().expand(6.0))) {
                if (!(living instanceof PlayerEntity)) {
                    living.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 300, 0));
                }
            }

            if (world instanceof ServerWorld sw) {
                sw.spawnParticles(ParticleTypes.END_ROD, this.getX(), this.getY() + 0.3, this.getZ(), 32, 1.2, 0.8, 1.2, 0.06);
                sw.spawnParticles(ParticleTypes.GLOW, this.getX(), this.getY() + 0.3, this.getZ(), 28, 1.4, 0.9, 1.4, 0.04);
            }
            this.discard();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient()) {
            this.getWorld().addParticle(ParticleTypes.END_ROD, this.getX(), this.getY(), this.getZ(), 0, 0.01, 0);
        }
    }
}
