package com.abyssalrealm.entity;

import com.abyssalrealm.block.ModBlocks;
import com.abyssalrealm.item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CrystalBeetleEntity extends PathAwareEntity {
    private int scanCooldown = 40;

    public CrystalBeetleEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 24.0)
                .add(EntityAttributes.GENERIC_ARMOR, 8.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.24)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 4.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.85));
        this.goalSelector.add(3, new LookAtEntityGoal(this, PlayerEntity.class, 6.0F));
        this.goalSelector.add(4, new LookAroundGoal(this));
        // Neutral: only retaliates if attacked
        this.targetSelector.add(1, new RevengeGoal(this));
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        return !AbyssalFaction.isAlly(target) && super.canTarget(target);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        boolean damaged = super.damage(source, amount);
        if (damaged && !this.getWorld().isClient()) {
            // Curls defensively into armored crystal shell!
            this.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 80, 2));
            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.BLOCK_AMETHYST_BLOCK_HIT, SoundCategory.NEUTRAL, 1.0F, 1.3F);
        }
        return damaged;
    }

    @Override
    public void tick() {
        super.tick();
        // Detects nearby Aetherium Ore with chime & cyan sparkles!
        if (--scanCooldown <= 0) {
            scanCooldown = 50;
            BlockPos origin = this.getBlockPos();
            boolean foundOre = false;
            outer:
            for (int dx = -6; dx <= 6; dx += 2) {
                for (int dy = -3; dy <= 3; dy += 2) {
                    for (int dz = -6; dz <= 6; dz += 2) {
                        if (this.getWorld().getBlockState(origin.add(dx, dy, dz)).isOf(ModBlocks.AETHERIUM_ORE)) {
                            foundOre = true;
                            break outer;
                        }
                    }
                }
            }
            if (foundOre) {
                if (this.getWorld().isClient()) {
                    for (int i = 0; i < 6; i++) {
                        this.getWorld().addParticle(ParticleTypes.GLOW,
                                this.getX() + (this.random.nextDouble() - 0.5) * 0.8,
                                this.getY() + 0.6,
                                this.getZ() + (this.random.nextDouble() - 0.5) * 0.8, 0, 0.05, 0);
                    }
                } else {
                    this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                            SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.NEUTRAL, 0.8F, 1.6F);
                }
            }
        }
    }

    @Override
    protected void dropEquipment(DamageSource source, int lootingMultiplier, boolean allowDrops) {
        super.dropEquipment(source, lootingMultiplier, allowDrops);
        this.dropStack(new ItemStack(Items.AMETHYST_SHARD, 1 + this.random.nextInt(3)));
        if (this.random.nextInt(5) == 0) {
            this.dropStack(new ItemStack(ModItems.RAW_AETHERIUM, 1));
        }
    }
}
