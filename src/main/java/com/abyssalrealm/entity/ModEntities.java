package com.abyssalrealm.entity;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.entity.attack.*;
import com.abyssalrealm.entity.boss.ForgedTitanBossEntity;
import com.abyssalrealm.entity.boss.VoidArchonBossEntity;
import com.abyssalrealm.entity.projectile.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;

public class ModEntities {
    // Original 3 Hostile Mobs & 2 Bosses
    public static final EntityType<ShadowStalkerEntity> SHADOW_STALKER = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "shadow_stalker"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, ShadowStalkerEntity::new)
                    .dimensions(EntityDimensions.fixed(0.7F, 2.2F))
                    .build()
    );

    public static final EntityType<CrystalSentinelEntity> CRYSTAL_SENTINEL = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "crystal_sentinel"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, CrystalSentinelEntity::new)
                    .dimensions(EntityDimensions.fixed(0.6F, 1.8F))
                    .build()
    );

    public static final EntityType<RockColossusEntity> ROCK_COLOSSUS = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "rock_colossus"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, RockColossusEntity::new)
                    .dimensions(EntityDimensions.fixed(1.4F, 2.7F))
                    .build()
    );

    public static final EntityType<VoidArchonBossEntity> VOID_ARCHON = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "void_archon"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, VoidArchonBossEntity::new)
                    .dimensions(EntityDimensions.fixed(1.5F, 4.2F))
                    .build()
    );

    public static final EntityType<ForgedTitanBossEntity> FORGED_TITAN = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "forged_titan"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, ForgedTitanBossEntity::new)
                    .dimensions(EntityDimensions.fixed(1.8F, 3.6F))
                    .build()
    );

    // 7 New Passive / Neutral Biome Fauna
    public static final EntityType<SporeJellyEntity> SPORE_JELLY = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "spore_jelly"),
            FabricEntityTypeBuilder.create(SpawnGroup.AMBIENT, SporeJellyEntity::new)
                    .dimensions(EntityDimensions.fixed(0.75F, 1.1F))
                    .build()
    );

    public static final EntityType<MidnightStagEntity> MIDNIGHT_STAG = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "midnight_stag"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, MidnightStagEntity::new)
                    .dimensions(EntityDimensions.fixed(0.95F, 1.85F))
                    .build()
    );

    public static final EntityType<AbyssalFireflyEntity> ABYSSAL_FIREFLY = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "abyssal_firefly"),
            FabricEntityTypeBuilder.create(SpawnGroup.AMBIENT, AbyssalFireflyEntity::new)
                    .dimensions(EntityDimensions.fixed(0.45F, 0.45F))
                    .build()
    );

    public static final EntityType<CrystalBeetleEntity> CRYSTAL_BEETLE = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "crystal_beetle"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, CrystalBeetleEntity::new)
                    .dimensions(EntityDimensions.fixed(0.8F, 0.65F))
                    .build()
    );

    public static final EntityType<VoidMantaEntity> VOID_MANTA = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "void_manta"),
            FabricEntityTypeBuilder.create(SpawnGroup.AMBIENT, VoidMantaEntity::new)
                    .dimensions(EntityDimensions.fixed(2.2F, 0.7F))
                    .build()
    );

    public static final EntityType<AshStriderEntity> ASH_STRIDER = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "ash_strider"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, AshStriderEntity::new)
                    .dimensions(EntityDimensions.fixed(1.0F, 1.4F))
                    .fireImmune()
                    .build()
    );

    public static final EntityType<EmberCrowEntity> EMBER_CROW = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "ember_crow"),
            FabricEntityTypeBuilder.create(SpawnGroup.AMBIENT, EmberCrowEntity::new)
                    .dimensions(EntityDimensions.fixed(0.55F, 0.7F))
                    .fireImmune()
                    .build()
    );

    // 6 New Aggressive Biome Mobs
    public static final EntityType<CanopyWeaverEntity> CANOPY_WEAVER = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "canopy_weaver"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, CanopyWeaverEntity::new)
                    .dimensions(EntityDimensions.fixed(1.2F, 0.85F))
                    .build()
    );

    public static final EntityType<SporeLurkerEntity> SPORE_LURKER = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "spore_lurker"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, SporeLurkerEntity::new)
                    .dimensions(EntityDimensions.fixed(0.95F, 0.9F))
                    .build()
    );

    public static final EntityType<PrismWispEntity> PRISM_WISP = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "prism_wisp"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, PrismWispEntity::new)
                    .dimensions(EntityDimensions.fixed(0.75F, 1.25F))
                    .build()
    );

    public static final EntityType<ObsidianHoundEntity> OBSIDIAN_HOUND = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "obsidian_hound"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, ObsidianHoundEntity::new)
                    .dimensions(EntityDimensions.fixed(0.85F, 1.0F))
                    .build()
    );

    public static final EntityType<MagmaCrawlerEntity> MAGMA_CRAWLER = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "magma_crawler"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, MagmaCrawlerEntity::new)
                    .dimensions(EntityDimensions.fixed(1.1F, 0.65F))
                    .fireImmune()
                    .build()
    );

    public static final EntityType<CinderWraithEntity> CINDER_WRAITH = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "cinder_wraith"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, CinderWraithEntity::new)
                    .dimensions(EntityDimensions.fixed(0.8F, 1.9F))
                    .fireImmune()
                    .build()
    );

    // Custom 3D Attack Entities & Projectiles
    public static final EntityType<CrystalShardEntity> CRYSTAL_SHARD = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "crystal_shard"),
            FabricEntityTypeBuilder.<CrystalShardEntity>create(SpawnGroup.MISC, CrystalShardEntity::new)
                    .dimensions(EntityDimensions.fixed(0.25F, 0.25F))
                    .trackRangeBlocks(64)
                    .trackedUpdateRate(10)
                    .build()
    );

    public static final EntityType<MagmaGlobEntity> MAGMA_GLOB = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "magma_glob"),
            FabricEntityTypeBuilder.<MagmaGlobEntity>create(SpawnGroup.MISC, MagmaGlobEntity::new)
                    .dimensions(EntityDimensions.fixed(0.35F, 0.35F))
                    .trackRangeBlocks(64)
                    .trackedUpdateRate(4)
                    .build()
    );

    public static final EntityType<CrystalSpikeEntity> CRYSTAL_SPIKE = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "crystal_spike"),
            FabricEntityTypeBuilder.<CrystalSpikeEntity>create(SpawnGroup.MISC, CrystalSpikeEntity::new)
                    .dimensions(EntityDimensions.fixed(0.8F, 1.5F))
                    .trackRangeBlocks(64)
                    .trackedUpdateRate(2)
                    .build()
    );

    public static final EntityType<TitanLaserBeamEntity> TITAN_LASER_BEAM = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "titan_laser_beam"),
            FabricEntityTypeBuilder.<TitanLaserBeamEntity>create(SpawnGroup.MISC, TitanLaserBeamEntity::new)
                    .dimensions(EntityDimensions.fixed(0.5F, 0.5F))
                    .trackRangeBlocks(96)
                    .trackedUpdateRate(2)
                    .build()
    );

    public static final EntityType<VoidShockwaveEntity> VOID_SHOCKWAVE = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "void_shockwave"),
            FabricEntityTypeBuilder.<VoidShockwaveEntity>create(SpawnGroup.MISC, VoidShockwaveEntity::new)
                    .dimensions(EntityDimensions.fixed(1.0F, 0.4F))
                    .trackRangeBlocks(96)
                    .trackedUpdateRate(2)
                    .build()
    );

    public static final EntityType<VoidLightningEntity> VOID_LIGHTNING = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "void_lightning"),
            FabricEntityTypeBuilder.<VoidLightningEntity>create(SpawnGroup.MISC, VoidLightningEntity::new)
                    .dimensions(EntityDimensions.fixed(1.0F, 3.0F))
                    .trackRangeBlocks(96)
                    .trackedUpdateRate(2)
                    .build()
    );

    // Player Throwable & Arrow Projectiles
    public static final EntityType<SporeBombEntity> SPORE_BOMB = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "spore_bomb"),
            FabricEntityTypeBuilder.<SporeBombEntity>create(SpawnGroup.MISC, SporeBombEntity::new)
                    .dimensions(EntityDimensions.fixed(0.25F, 0.25F))
                    .trackRangeBlocks(64)
                    .trackedUpdateRate(10)
                    .build()
    );

    public static final EntityType<LightFlaskEntity> LIGHT_FLASK = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "light_flask"),
            FabricEntityTypeBuilder.<LightFlaskEntity>create(SpawnGroup.MISC, LightFlaskEntity::new)
                    .dimensions(EntityDimensions.fixed(0.25F, 0.25F))
                    .trackRangeBlocks(64)
                    .trackedUpdateRate(10)
                    .build()
    );

    public static final EntityType<ShadowPearlEntity> SHADOW_PEARL = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "shadow_pearl"),
            FabricEntityTypeBuilder.<ShadowPearlEntity>create(SpawnGroup.MISC, ShadowPearlEntity::new)
                    .dimensions(EntityDimensions.fixed(0.25F, 0.25F))
                    .trackRangeBlocks(64)
                    .trackedUpdateRate(10)
                    .build()
    );

    public static final EntityType<SporeArrowEntity> SPORE_ARROW = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "spore_arrow"),
            FabricEntityTypeBuilder.<SporeArrowEntity>create(SpawnGroup.MISC, SporeArrowEntity::new)
                    .dimensions(EntityDimensions.fixed(0.5F, 0.5F))
                    .trackRangeBlocks(64)
                    .trackedUpdateRate(20)
                    .build()
    );

    public static final EntityType<EmberArrowEntity> EMBER_ARROW = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "ember_arrow"),
            FabricEntityTypeBuilder.<EmberArrowEntity>create(SpawnGroup.MISC, EmberArrowEntity::new)
                    .dimensions(EntityDimensions.fixed(0.5F, 0.5F))
                    .trackRangeBlocks(64)
                    .trackedUpdateRate(20)
                    .build()
    );

    public static final EntityType<VoidSingularityEntity> VOID_SINGULARITY = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "void_singularity"),
            FabricEntityTypeBuilder.<VoidSingularityEntity>create(SpawnGroup.MISC, VoidSingularityEntity::new)
                    .dimensions(EntityDimensions.fixed(1.4F, 1.4F))
                    .trackRangeBlocks(96)
                    .trackedUpdateRate(2)
                    .build()
    );

    public static final EntityType<ThroneSeatEntity> THRONE_SEAT = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AbyssalRealm.MOD_ID, "throne_seat"),
            FabricEntityTypeBuilder.<ThroneSeatEntity>create(SpawnGroup.MISC, ThroneSeatEntity::new)
                    .dimensions(EntityDimensions.fixed(0.01F, 0.01F))
                    .fireImmune()
                    .disableSummon()
                    .trackRangeBlocks(32)
                    .trackedUpdateRate(20)
                    .build()
    );

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(SHADOW_STALKER, ShadowStalkerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CRYSTAL_SENTINEL, CrystalSentinelEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ROCK_COLOSSUS, RockColossusEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(VOID_ARCHON, VoidArchonBossEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FORGED_TITAN, ForgedTitanBossEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(SPORE_JELLY, SporeJellyEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(MIDNIGHT_STAG, MidnightStagEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ABYSSAL_FIREFLY, AbyssalFireflyEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CRYSTAL_BEETLE, CrystalBeetleEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(VOID_MANTA, VoidMantaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ASH_STRIDER, AshStriderEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(EMBER_CROW, EmberCrowEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(CANOPY_WEAVER, CanopyWeaverEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SPORE_LURKER, SporeLurkerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(PRISM_WISP, PrismWispEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(OBSIDIAN_HOUND, ObsidianHoundEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(MAGMA_CRAWLER, MagmaCrawlerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CINDER_WRAITH, CinderWraithEntity.createAttributes());
    }

    public static void registerSpawnRestrictions() {
        // Subterranean fliers & ambient creatures spawn freely in cavern air
        SpawnRestriction.register(CRYSTAL_SENTINEL, SpawnRestriction.Location.NO_RESTRICTIONS, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) -> world.getBlockState(pos).isAir() && world.getBlockState(pos.up()).isAir());
        SpawnRestriction.register(SPORE_JELLY, SpawnRestriction.Location.NO_RESTRICTIONS, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) -> world.getBlockState(pos).isAir());
        SpawnRestriction.register(ABYSSAL_FIREFLY, SpawnRestriction.Location.NO_RESTRICTIONS, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) -> world.getBlockState(pos).isAir());
        SpawnRestriction.register(VOID_MANTA, SpawnRestriction.Location.NO_RESTRICTIONS, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) -> pos.getY() >= 55 && pos.getY() <= 125 && world.getBlockState(pos).isAir() && world.getBlockState(pos.up()).isAir());
        SpawnRestriction.register(EMBER_CROW, SpawnRestriction.Location.NO_RESTRICTIONS, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) -> world.getBlockState(pos).isAir());
        SpawnRestriction.register(PRISM_WISP, SpawnRestriction.Location.NO_RESTRICTIONS, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) -> world.getBlockState(pos).isAir());
        SpawnRestriction.register(CINDER_WRAITH, SpawnRestriction.Location.NO_RESTRICTIONS, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                (type, world, reason, pos, random) -> world.getBlockState(pos).isAir());

        // Ground fauna & hostile mobs (including Shadow Stalker & Rock Colossus!)
        SpawnRestriction.register(SHADOW_STALKER, SpawnRestriction.Location.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, ModEntities::canSpawnOnSafeCavernFloor);
        SpawnRestriction.register(ROCK_COLOSSUS, SpawnRestriction.Location.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, ModEntities::canSpawnOnSafeCavernFloor);
        SpawnRestriction.register(MIDNIGHT_STAG, SpawnRestriction.Location.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, ModEntities::canSpawnOnSafeCavernFloor);
        SpawnRestriction.register(CRYSTAL_BEETLE, SpawnRestriction.Location.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, ModEntities::canSpawnOnSafeCavernFloor);
        SpawnRestriction.register(ASH_STRIDER, SpawnRestriction.Location.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, ModEntities::canSpawnOnSafeCavernFloor);
        SpawnRestriction.register(CANOPY_WEAVER, SpawnRestriction.Location.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, ModEntities::canSpawnOnSafeCavernFloor);
        SpawnRestriction.register(SPORE_LURKER, SpawnRestriction.Location.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, ModEntities::canSpawnOnSafeCavernFloor);
        SpawnRestriction.register(OBSIDIAN_HOUND, SpawnRestriction.Location.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, ModEntities::canSpawnOnSafeCavernFloor);
        SpawnRestriction.register(MAGMA_CRAWLER, SpawnRestriction.Location.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, ModEntities::canSpawnOnSafeCavernFloor);
    }

    private static <T extends MobEntity> boolean canSpawnOnSafeCavernFloor(
            EntityType<T> type, net.minecraft.world.ServerWorldAccess world, net.minecraft.entity.SpawnReason reason,
            net.minecraft.util.math.BlockPos pos, net.minecraft.util.math.random.Random random) {
        if (pos.getY() < 20 || pos.getY() > 108) return false;
        net.minecraft.block.BlockState atPos = world.getBlockState(pos);
        net.minecraft.block.BlockState above = world.getBlockState(pos.up());
        if (!atPos.getCollisionShape(world, pos).isEmpty() || !atPos.getFluidState().isEmpty()) return false;
        if (!above.getCollisionShape(world, pos.up()).isEmpty() || !above.getFluidState().isEmpty()) return false;
        net.minecraft.util.math.BlockPos floorPos = pos.down();
        if (!world.getBlockState(floorPos).isSolidBlock(world, floorPos)) return false;

        // During chunk generation, world is a bounded ChunkRegion: NEVER read out-of-bounds neighbor chunks!
        int checked = 0;
        int solidNeighbors = 0;
        net.minecraft.util.math.BlockPos[] neighbors = new net.minecraft.util.math.BlockPos[]{
                floorPos.north(), floorPos.south(), floorPos.east(), floorPos.west()
        };
        for (net.minecraft.util.math.BlockPos n : neighbors) {
            if (world.isChunkLoaded(n.getX() >> 4, n.getZ() >> 4)) {
                checked++;
                if (world.getBlockState(n).isSolidBlock(world, n)) {
                    solidNeighbors++;
                }
            }
        }
        int required = Math.min(2, checked);
        return solidNeighbors >= required && MobEntity.canMobSpawn(type, world, reason, pos, random);
    }

    public static void registerModEntities() {
        AbyssalRealm.LOGGER.info("Registering Mod Entities for " + AbyssalRealm.MOD_ID);
        registerAttributes();
        registerSpawnRestrictions();
    }
}
