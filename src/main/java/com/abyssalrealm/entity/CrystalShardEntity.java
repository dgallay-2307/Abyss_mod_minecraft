package com.abyssalrealm.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.World;

public class CrystalShardEntity extends ThrownItemEntity {
    public CrystalShardEntity(EntityType<? extends ThrownItemEntity> entityType, World world) {
        super(entityType, world);
    }

    public CrystalShardEntity(World world, LivingEntity owner) {
        super(ModEntities.CRYSTAL_SHARD, owner, world);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.AMETHYST_SHARD;
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);
        if (!this.getWorld().isClient()) {
            boolean friendlyFire = !(this.getOwner() instanceof PlayerEntity) && AbyssalFaction.isAlly(entityHitResult.getEntity());
            if (entityHitResult.getEntity() instanceof LivingEntity target && target != this.getOwner() && !friendlyFire) {
                DamageSource source = this.getWorld().getDamageSources().thrown(this, this.getOwner());
                float dmg = (this.getOwner() instanceof PlayerEntity) ? 8.0F : 6.0F;
                target.damage(source, dmg);
                // Slowness II for 5 seconds (100 ticks)
                target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 1));
            }
            playImpactEffects();
            this.discard();
        }
    }

    @Override
    protected void onBlockHit(BlockHitResult blockHitResult) {
        super.onBlockHit(blockHitResult);
        if (!this.getWorld().isClient()) {
            playImpactEffects();
            this.discard();
        }
    }

    private void playImpactEffects() {
        this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.BLOCK_AMETHYST_CLUSTER_BREAK, SoundCategory.HOSTILE, 1.0F, 1.2F);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient()) {
            this.getWorld().addParticle(ParticleTypes.PORTAL, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
        }
    }
}
