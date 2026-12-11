package com.abyssalrealm.entity.boss;

import com.abyssalrealm.entity.AbyssalFaction;
import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.entity.ShadowStalkerEntity;
import com.abyssalrealm.entity.attack.VoidLightningEntity;
import com.abyssalrealm.entity.attack.VoidShockwaveEntity;
import com.abyssalrealm.entity.attack.VoidSingularityEntity;
import com.abyssalrealm.item.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public class VoidArchonBossEntity extends HostileEntity {
    private final ServerBossBar bossBar;
    private int attackTimer = 0;
    private boolean minionsSpawned = false;

    public VoidArchonBossEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.setPersistent();
        this.bossBar = (ServerBossBar) new ServerBossBar(
                Text.translatable("entity.abyssalrealm.void_archon"),
                BossBar.Color.PURPLE,
                BossBar.Style.NOTCHED_10
        ).setDarkenSky(true);
    }

    @Override
    public boolean cannotDespawn() {
        return true;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 350.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.32)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 14.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.8)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.2, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.9));
        this.goalSelector.add(5, new LookAtEntityGoal(this, PlayerEntity.class, 16.0F));
        this.goalSelector.add(6, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        if (AbyssalFaction.isAlly(target)) {
            return false;
        }
        return super.canTarget(target);
    }

    @Override
    public void setTarget(LivingEntity target) {
        if (AbyssalFaction.isAlly(target)) {
            return;
        }
        super.setTarget(target);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        float healthPct = this.getHealth() / this.getMaxHealth();
        // Phase 2 (<60% HP): Invulnerable to projectiles
        if (healthPct < 0.60F && source.isIn(DamageTypeTags.IS_PROJECTILE)) {
            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.ITEM_SHIELD_BLOCK, SoundCategory.HOSTILE, 1.2F, 0.8F);
            return false;
        }
        return super.damage(source, amount);
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());

        float healthPct = this.getHealth() / this.getMaxHealth();
        attackTimer++;

        // Phase 1 (100% - 60%): Ground Shockwave
        if (healthPct >= 0.60F) {
            if (attackTimer >= 100) {
                attackTimer = 0;
                triggerGroundShockwave();
            }
        }
        // Phase 2 (60% - 25%): Purple lightning + minion summons
        else if (healthPct >= 0.25F) {
            if (!minionsSpawned && !this.getWorld().isClient()) {
                minionsSpawned = true;
                spawnShadowMinions();
            }

            if (attackTimer >= 90) {
                attackTimer = 0;
                triggerPurpleLightning();
            }
        }
        // Phase 3 (< 25%): Enrage + Black Hole
        else {
            // Apply constant buffs
            this.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 40, 1, false, false));
            this.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 40, 1, false, false));

            if (attackTimer >= 40) {
                attackTimer = 0;
                triggerBlackHolePull();
            }
        }
    }

    private void triggerGroundShockwave() {
        World world = this.getWorld();
        world.playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.HOSTILE, 1.2F, 0.7F);

        if (!world.isClient()) {
            VoidShockwaveEntity shockwave = new VoidShockwaveEntity(world, this.getX(), this.getY() + 0.05, this.getZ());
            world.spawnEntity(shockwave);
        }

        if (world instanceof ServerWorld serverWorld) {
            serverWorld.spawnParticles(ParticleTypes.DRAGON_BREATH, this.getX(), this.getY() + 0.2, this.getZ(),
                    45, 3.5, 0.2, 3.5, 0.1);
        }

        Box box = this.getBoundingBox().expand(7.0, 2.0, 7.0);
        List<LivingEntity> targets = world.getNonSpectatingEntities(LivingEntity.class, box);
        for (LivingEntity target : targets) {
            if (target != this && !AbyssalFaction.isAlly(target)) {
                target.damage(world.getDamageSources().mobAttack(this), 8.0F);
                Vec3d away = target.getPos().subtract(this.getPos()).normalize().multiply(1.2);
                target.addVelocity(away.x, 0.5, away.z);
                target.velocityModified = true;
            }
        }
    }

    private void spawnShadowMinions() {
        World world = this.getWorld();
        if (world.isClient()) return;

        for (int i = 0; i < 3; i++) {
            ShadowStalkerEntity stalker = new ShadowStalkerEntity(ModEntities.SHADOW_STALKER, world);
            double angle = (i * 2.0 * Math.PI) / 3.0;
            stalker.refreshPositionAndAngles(this.getX() + Math.cos(angle) * 3.0, this.getY(), this.getZ() + Math.sin(angle) * 3.0, 0, 0);
            world.spawnEntity(stalker);
        }
        world.playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.ENTITY_WITHER_SPAWN, SoundCategory.HOSTILE, 1.0F, 1.2F);
    }

    private void triggerPurpleLightning() {
        World world = this.getWorld();
        LivingEntity target = this.getTarget();
        if (target != null && !world.isClient() && world instanceof ServerWorld serverWorld) {
            VoidLightningEntity lightning = new VoidLightningEntity(world, target.getX(), target.getY(), target.getZ(), this);
            world.spawnEntity(lightning);
            serverWorld.spawnParticles(ParticleTypes.DRAGON_BREATH, target.getX(), target.getY(), target.getZ(),
                    30, 1.0, 1.0, 1.0, 0.2);
        }
    }

    private void triggerBlackHolePull() {
        World world = this.getWorld();
        world.playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.HOSTILE, 1.2F, 0.6F);

        if (!world.isClient()) {
            VoidSingularityEntity singularity = new VoidSingularityEntity(world, this.getX(), this.getY() + 2.2, this.getZ());
            world.spawnEntity(singularity);
        }

        if (world instanceof ServerWorld serverWorld) {
            serverWorld.spawnParticles(ParticleTypes.PORTAL, this.getX(), this.getY() + 2.2, this.getZ(),
                    50, 2.0, 2.0, 2.0, 0.4);
        }

        Box pullBox = this.getBoundingBox().expand(18.0);
        List<PlayerEntity> players = world.getEntitiesByClass(PlayerEntity.class, pullBox, Entity::isAlive);
        for (PlayerEntity player : players) {
            Vec3d diff = this.getPos().subtract(player.getPos());
            Vec3d pull = diff.normalize().multiply(0.35);
            player.addVelocity(pull.x, 0.08, pull.z);
            player.velocityModified = true;
        }
    }

    @Override
    protected void dropEquipment(DamageSource source, int lootingMultiplier, boolean allowDrops) {
        super.dropEquipment(source, lootingMultiplier, allowDrops);
        this.dropStack(new ItemStack(ModItems.VOID_BLADE));
        this.dropStack(new ItemStack(ModItems.ARCHON_CROWN));
        this.dropStack(new ItemStack(ModItems.ECLIPSE_ESSENCE, 2 + this.random.nextInt(3)));
    }

    @Override
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        this.bossBar.addPlayer(player);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        this.bossBar.removePlayer(player);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient()) {
            float healthPct = this.getHealth() / this.getMaxHealth();
            if (healthPct < 0.25F) {
                // Rage particles
                for (int i = 0; i < 3; i++) {
                    double x = this.getX() + (this.random.nextDouble() - 0.5) * 1.5;
                    double y = this.getY() + this.random.nextDouble() * 3.5;
                    double z = this.getZ() + (this.random.nextDouble() - 0.5) * 1.5;
                    this.getWorld().addParticle(ParticleTypes.SOUL_FIRE_FLAME, x, y, z, 0.0, 0.05, 0.0);
                }
            }
        }
    }
}
