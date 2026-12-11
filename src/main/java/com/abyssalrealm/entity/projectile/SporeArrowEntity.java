package com.abyssalrealm.entity.projectile;

import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.world.World;

public class SporeArrowEntity extends PersistentProjectileEntity {
    public SporeArrowEntity(EntityType<? extends PersistentProjectileEntity> type, World world) {
        super(type, world);
        this.setDamage(2.5);
    }

    public SporeArrowEntity(World world, LivingEntity owner) {
        super(ModEntities.SPORE_ARROW, owner, world);
        this.setDamage(2.5);
    }

    @Override
    protected ItemStack asItemStack() {
        return new ItemStack(ModItems.SPORE_ARROW);
    }

    @Override
    protected void onHit(LivingEntity target) {
        super.onHit(target);
        target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 120, 1));
        target.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 80, 0));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient() && !this.inGround) {
            this.getWorld().addParticle(ParticleTypes.WARPED_SPORE, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
        }
    }
}
