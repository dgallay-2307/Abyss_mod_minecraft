package com.abyssalrealm.entity.projectile;

import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.item.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class ShadowPearlEntity extends ThrownItemEntity {
    public ShadowPearlEntity(EntityType<? extends ThrownItemEntity> type, World world) {
        super(type, world);
    }

    public ShadowPearlEntity(World world, LivingEntity owner) {
        super(ModEntities.SHADOW_PEARL, owner, world);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.SHADOW_PEARL;
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient()) {
            Entity owner = this.getOwner();
            if (owner instanceof LivingEntity living && living.isAlive() && living.getWorld() == this.getWorld()) {
                living.fallDistance = 0.0F;
                living.requestTeleport(this.getX(), this.getY() + 0.25, this.getZ());
                living.fallDistance = 0.0F;
                this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                        SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.PLAYERS, 1.0F, 1.25F);
                if (this.getWorld() instanceof ServerWorld sw) {
                    sw.spawnParticles(ParticleTypes.PORTAL, this.getX(), this.getY() + 0.8, this.getZ(), 36, 0.5, 0.8, 0.5, 0.15);
                    sw.spawnParticles(ParticleTypes.DRAGON_BREATH, this.getX(), this.getY() + 0.5, this.getZ(), 14, 0.4, 0.5, 0.4, 0.04);
                }
            }
            this.discard();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient()) {
            this.getWorld().addParticle(ParticleTypes.PORTAL, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
        }
        if (!this.getWorld().isClient() && this.age > 60) {
            this.discard();
        }
    }
}
