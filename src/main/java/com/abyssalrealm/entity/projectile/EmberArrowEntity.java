package com.abyssalrealm.entity.projectile;

import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

public class EmberArrowEntity extends PersistentProjectileEntity {
    public EmberArrowEntity(EntityType<? extends PersistentProjectileEntity> type, World world) {
        super(type, world);
        this.setDamage(3.2);
    }

    public EmberArrowEntity(World world, LivingEntity owner) {
        super(ModEntities.EMBER_ARROW, owner, world);
        this.setDamage(3.2);
    }

    @Override
    protected ItemStack asItemStack() {
        return new ItemStack(ModItems.EMBER_ARROW);
    }

    @Override
    protected void onHit(LivingEntity target) {
        super.onHit(target);
        target.setOnFireFor(6);
        if (!this.getWorld().isClient() && this.getWorld() instanceof ServerWorld sw) {
            sw.spawnParticles(ParticleTypes.DRAGON_BREATH, target.getX(), target.getY() + 1.0, target.getZ(), 16, 0.4, 0.5, 0.4, 0.05);
            sw.spawnParticles(ParticleTypes.FLAME, target.getX(), target.getY() + 1.0, target.getZ(), 10, 0.3, 0.4, 0.3, 0.04);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient() && !this.inGround) {
            this.getWorld().addParticle(ParticleTypes.FLAME, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
            this.getWorld().addParticle(ParticleTypes.DRAGON_BREATH, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
        }
    }
}
