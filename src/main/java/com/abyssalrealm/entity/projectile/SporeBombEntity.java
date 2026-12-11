package com.abyssalrealm.entity.projectile;

import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.item.ModItems;
import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

public class SporeBombEntity extends ThrownItemEntity {
    public SporeBombEntity(EntityType<? extends ThrownItemEntity> type, World world) {
        super(type, world);
    }

    public SporeBombEntity(World world, LivingEntity owner) {
        super(ModEntities.SPORE_BOMB, owner, world);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.SPORE_BOMB;
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient()) {
            World world = this.getWorld();
            world.playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.ENTITY_SPLASH_POTION_BREAK, SoundCategory.PLAYERS, 1.1F, 0.85F);

            Box area = this.getBoundingBox().expand(4.2, 2.5, 4.2);
            for (LivingEntity target : world.getNonSpectatingEntities(LivingEntity.class, area)) {
                if (target != this.getOwner()) {
                    target.damage(world.getDamageSources().thrown(this, this.getOwner()), 4.0F);
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 120, 1));
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 100, 0));
                }
            }

            AreaEffectCloudEntity cloud = new AreaEffectCloudEntity(world, this.getX(), this.getY(), this.getZ());
            if (this.getOwner() instanceof LivingEntity livingOwner) {
                cloud.setOwner(livingOwner);
            }
            cloud.setRadius(3.5F);
            cloud.setRadiusOnUse(-0.35F);
            cloud.setDuration(100);
            cloud.setColor(0x24B47E);
            cloud.addEffect(new StatusEffectInstance(StatusEffects.POISON, 80, 1));
            cloud.addEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 60, 0));
            world.spawnEntity(cloud);

            if (world instanceof ServerWorld sw) {
                sw.spawnParticles(ParticleTypes.WARPED_SPORE, this.getX(), this.getY() + 0.4, this.getZ(), 45, 1.6, 0.7, 1.6, 0.08);
                sw.spawnParticles(ParticleTypes.GLOW, this.getX(), this.getY() + 0.4, this.getZ(), 20, 1.4, 0.6, 1.4, 0.05);
            }
            this.discard();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient()) {
            this.getWorld().addParticle(ParticleTypes.WARPED_SPORE, this.getX(), this.getY(), this.getZ(), 0, 0.02, 0);
        }
    }
}
