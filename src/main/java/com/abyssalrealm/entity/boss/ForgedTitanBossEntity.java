package com.abyssalrealm.entity.boss;

import com.abyssalrealm.block.ModBlocks;
import com.abyssalrealm.entity.AbyssalFaction;
import com.abyssalrealm.entity.attack.CrystalSpikeEntity;
import com.abyssalrealm.entity.attack.TitanLaserBeamEntity;
import com.abyssalrealm.item.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ForgedTitanBossEntity extends IronGolemEntity {
    private final ServerBossBar bossBar;
    private int attackCycleTimer = 0;

    public ForgedTitanBossEntity(EntityType<? extends IronGolemEntity> entityType, World world) {
        super(entityType, world);
        this.setPersistent();
        this.bossBar = (ServerBossBar) new ServerBossBar(
                Text.translatable("entity.abyssalrealm.forged_titan"),
                BossBar.Color.RED,
                BossBar.Style.PROGRESS
        ).setDarkenSky(true);
    }

    @Override
    public boolean cannotDespawn() {
        return true;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return IronGolemEntity.createIronGolemAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 450.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.24)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 18.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 36.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.7));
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
    protected void mobTick() {
        super.mobTick();
        this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());

        attackCycleTimer++;
        LivingEntity target = this.getTarget();

        if (target != null && !this.getWorld().isClient()) {
            if (attackCycleTimer % 120 == 40) {
                summonCrystalSpikes(target);
            }

            if (attackCycleTimer % 140 == 90) {
                fireSonicLaserBeam(target);
            }

            if (attackCycleTimer % 160 == 130) {
                spawnMagmaTrap(target);
            }
        }
    }

    private void summonCrystalSpikes(LivingEntity target) {
        World world = this.getWorld();
        world.playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.BLOCK_AMETHYST_CLUSTER_BREAK, SoundCategory.HOSTILE, 1.5F, 0.7F);

        double dx = target.getX() - this.getX();
        double dz = target.getZ() - this.getZ();
        float yaw = (float) (MathHelper.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0F;

        int spikeCount = 8;
        for (int i = 1; i <= spikeCount; i++) {
            double px = this.getX() + (dx / spikeCount) * i;
            double pz = this.getZ() + (dz / spikeCount) * i;
            double py = this.getY();
            CrystalSpikeEntity spike = new CrystalSpikeEntity(world, px, py, pz, yaw, i * 2, this);
            world.spawnEntity(spike);
        }
    }

    private void fireSonicLaserBeam(LivingEntity target) {
        World world = this.getWorld();
        world.playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.ENTITY_WARDEN_SONIC_BOOM, SoundCategory.HOSTILE, 1.5F, 1.0F);

        Vec3d origin = new Vec3d(this.getX(), this.getY() + 2.3, this.getZ());
        Vec3d targetPos = target.getEyePos();
        Vec3d dir = targetPos.subtract(origin).normalize();

        if (!world.isClient()) {
            TitanLaserBeamEntity beam = new TitanLaserBeamEntity(world, origin, targetPos);
            world.spawnEntity(beam);
        }

        if (world instanceof ServerWorld serverWorld) {
            double dist = origin.distanceTo(targetPos);
            for (double d = 1.0; d < dist + 1.0; d += 1.0) {
                Vec3d point = origin.add(dir.multiply(d));
                serverWorld.spawnParticles(ParticleTypes.DRAGON_BREATH, point.x, point.y, point.z, 2, 0.1, 0.1, 0.1, 0.02);
            }
        }

        target.damage(world.getDamageSources().mobAttack(this), 15.0F);
        target.takeKnockback(1.5, -dir.x, -dir.z);
    }

    private void spawnMagmaTrap(LivingEntity target) {
        World world = this.getWorld();
        BlockPos targetBlock = target.getBlockPos().down();
        BlockState currentState = world.getBlockState(targetBlock);

        if (!currentState.isAir() && currentState.getBlock() != Blocks.BEDROCK) {
            world.setBlockState(targetBlock, ModBlocks.PURPLE_MAGMA_BLOCK.getDefaultState());
            world.playSound(null, target.getX(), target.getY(), target.getZ(),
                    SoundEvents.BLOCK_LAVA_EXTINGUISH, SoundCategory.HOSTILE, 1.0F, 0.8F);

            if (world instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(ParticleTypes.DRAGON_BREATH, target.getX(), target.getY() + 0.1, target.getZ(),
                        25, 0.5, 0.1, 0.5, 0.05);
            }
        }
    }

    @Override
    protected void dropEquipment(DamageSource source, int lootingMultiplier, boolean allowDrops) {
        super.dropEquipment(source, lootingMultiplier, allowDrops);
        this.dropStack(new ItemStack(ModItems.ABYSSAL_CORE, 3 + this.random.nextInt(3)));
        this.dropStack(new ItemStack(ModItems.TITAN_FORGED_PLATING, 2 + this.random.nextInt(3)));
        this.dropStack(new ItemStack(ModItems.TITAN_FORGEHAMMER));
        this.dropStack(new ItemStack(ModItems.TITAN_LASER_CORE));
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
            double cx = this.getX();
            double cy = this.getY() + 2.2;
            double cz = this.getZ();
            this.getWorld().addParticle(ParticleTypes.GLOW, cx, cy, cz, 0.0, 0.01, 0.0);
            if (this.random.nextInt(3) == 0) {
                this.getWorld().addParticle(ParticleTypes.PORTAL, cx, cy, cz,
                        (this.random.nextDouble() - 0.5) * 0.3,
                        (this.random.nextDouble() - 0.5) * 0.3,
                        (this.random.nextDouble() - 0.5) * 0.3);
            }
        }
    }
}
