package com.abyssalrealm.world;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.entity.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;

import java.util.List;

/**
 * Keeps every Abyssal Realm biome's ground & aerial ecosystem (both passive fauna
 * and biome-specific predators) visibly alive and diverse around players, even at
 * high render distances and on sloped/vegetated cavern floors.
 */
public class AbyssalEcosystemSpawner {
    private static int tickCounter = 0;

    public static void register() {
        ServerTickEvents.END_WORLD_TICK.register(world -> {
            if (!world.getRegistryKey().equals(AbyssalRealm.ABYSSAL_REALM_WORLD_KEY)) {
                return;
            }
            if (++tickCounter < 40) { // every 2 seconds
                return;
            }
            tickCounter = 0;

            if (world.getPlayers().isEmpty() || !world.getServer().isRunning()) {
                return;
            }

            for (ServerPlayerEntity player : world.getPlayers()) {
                if (player.isSpectator()) continue;
                tryPopulateAroundPlayer(world, player);
            }
        });
    }

    private static void tryPopulateAroundPlayer(ServerWorld world, ServerPlayerEntity player) {
        Box area = player.getBoundingBox().expand(48.0, 40.0, 48.0);
        Random rng = world.getRandom();

        // 1) Ground Passive Fauna (separate cap so flyers NEVER starve ground animals like Ash Striders!)
        List<Entity> nearbyGroundFauna = world.getOtherEntities(player, area, AbyssalEcosystemSpawner::isGroundFauna);
        if (nearbyGroundFauna.size() < 10) {
            BlockPos groundPos = findCandidateFloor(world, player, 12.0, 38.0, 8, rng);
            if (groundPos != null) {
                String biomeId = getBiomePath(world, groundPos);
                spawnGroundFauna(world, groundPos, biomeId, rng);
            }
        }

        // 2) Aerial / Ambient Fauna (separate cap)
        List<Entity> nearbyAerialFauna = world.getOtherEntities(player, area, AbyssalEcosystemSpawner::isAerialFauna);
        if (nearbyAerialFauna.size() < 14) {
            BlockPos groundPos = findCandidateFloor(world, player, 14.0, 42.0, 6, rng);
            if (groundPos != null) {
                String biomeId = getBiomePath(world, groundPos);
                spawnAerialFauna(world, groundPos, biomeId, rng);
            }
        }

        // 3) Biome-Specific New Predators (NEVER blocked by passive fauna cap or vanilla Stalkers/Sentinels!)
        if (world.getDifficulty() != Difficulty.PEACEFUL) {
            List<Entity> nearbyBiomePredators = world.getOtherEntities(player, area, AbyssalEcosystemSpawner::isNewBiomePredator);
            if (nearbyBiomePredators.size() < 12) {
                BlockPos groundPos = findCandidateFloor(world, player, 14.0, 40.0, 8, rng);
                if (groundPos != null) {
                    String biomeId = getBiomePath(world, groundPos);
                    spawnDiverseBiomeHostile(world, groundPos, biomeId, nearbyBiomePredators, rng);
                }
            }
        }
    }

    private static String getBiomePath(ServerWorld world, BlockPos pos) {
        return world.getBiome(pos).getKey().map(k -> k.getValue().getPath()).orElse("crystal_peaks");
    }

    private static BlockPos findCandidateFloor(ServerWorld world, ServerPlayerEntity player, double minDist, double maxDist, int attempts, Random rng) {
        for (int i = 0; i < attempts; i++) {
            double angle = rng.nextDouble() * Math.PI * 2.0;
            double dist = minDist + rng.nextDouble() * (maxDist - minDist);
            int sx = (int) Math.round(player.getX() + Math.cos(angle) * dist);
            int sz = (int) Math.round(player.getZ() + Math.sin(angle) * dist);
            if (!world.isChunkLoaded(sx >> 4, sz >> 4)) continue;

            int floorY = findSafeFloor(world, sx, sz, (int) player.getY());
            if (floorY >= 0) {
                return new BlockPos(sx, floorY, sz);
            }
        }
        return null;
    }

    private static void spawnGroundFauna(ServerWorld world, BlockPos groundPos, String biomePath, Random rng) {
        switch (biomePath) {
            case "luminescent_forest" -> spawnGroundGroup(world, ModEntities.MIDNIGHT_STAG, groundPos, 2, rng);
            case "corrupted_lands" -> spawnGroundGroup(world, ModEntities.ASH_STRIDER, groundPos, 2, rng);
            default -> spawnGroundGroup(world, ModEntities.CRYSTAL_BEETLE, groundPos, 2, rng);
        }
    }

    private static void spawnAerialFauna(ServerWorld world, BlockPos groundPos, String biomePath, Random rng) {
        int roll = rng.nextInt(100);
        switch (biomePath) {
            case "luminescent_forest" -> {
                if (roll < 45) spawnAirGroup(world, ModEntities.SPORE_JELLY, groundPos, 2, 4, 14, rng);
                else if (roll < 85) spawnAirGroup(world, ModEntities.ABYSSAL_FIREFLY, groundPos, 3, 2, 10, rng);
                else spawnAirGroup(world, ModEntities.VOID_MANTA, groundPos, 1, 12, 26, rng);
            }
            case "corrupted_lands" -> spawnAirGroup(world, ModEntities.EMBER_CROW, groundPos, 2, 3, 12, rng);
            default -> { // crystal_peaks (with upside-down blue forest ceiling!)
                if (roll < 42) spawnAirGroup(world, ModEntities.VOID_MANTA, groundPos, 2, 14, 30, rng);
                else if (roll < 72) spawnAirGroup(world, ModEntities.SPORE_JELLY, groundPos, 2, 10, 26, rng);
                else spawnAirGroup(world, ModEntities.ABYSSAL_FIREFLY, groundPos, 3, 4, 16, rng);
            }
        }
    }

    private static void spawnDiverseBiomeHostile(ServerWorld world, BlockPos groundPos, String biomePath, List<Entity> nearby, Random rng) {
        switch (biomePath) {
            case "luminescent_forest" -> {
                long weavers = nearby.stream().filter(e -> e instanceof CanopyWeaverEntity).count();
                long lurkers = nearby.stream().filter(e -> e instanceof SporeLurkerEntity).count();
                if (lurkers < weavers || (lurkers == weavers && rng.nextBoolean())) {
                    spawnGroundGroup(world, ModEntities.SPORE_LURKER, groundPos, 2, rng);
                } else {
                    spawnGroundGroup(world, ModEntities.CANOPY_WEAVER, groundPos, 2, rng);
                }
            }
            case "corrupted_lands" -> {
                long crawlers = nearby.stream().filter(e -> e instanceof MagmaCrawlerEntity).count();
                long wraiths = nearby.stream().filter(e -> e instanceof CinderWraithEntity).count();
                if (crawlers <= wraiths) {
                    spawnGroundGroup(world, ModEntities.MAGMA_CRAWLER, groundPos, 2, rng);
                } else {
                    spawnAirGroup(world, ModEntities.CINDER_WRAITH, groundPos, 2, 4, 12, rng);
                }
            }
            default -> { // crystal_peaks: Obsidian Hounds, Canopy Weavers (from ceiling forest!), and Prism Wisps
                long hounds = nearby.stream().filter(e -> e instanceof ObsidianHoundEntity).count();
                long weavers = nearby.stream().filter(e -> e instanceof CanopyWeaverEntity).count();
                long wisps = nearby.stream().filter(e -> e instanceof PrismWispEntity).count();
                if (hounds <= weavers && hounds <= wisps) {
                    spawnGroundGroup(world, ModEntities.OBSIDIAN_HOUND, groundPos, 2, rng);
                } else if (weavers <= wisps) {
                    spawnGroundGroup(world, ModEntities.CANOPY_WEAVER, groundPos, 2, rng);
                } else {
                    spawnAirGroup(world, ModEntities.PRISM_WISP, groundPos, 2, 5, 14, rng);
                }
            }
        }
    }

    private static boolean spawnGroundGroup(ServerWorld world, EntityType<? extends MobEntity> type, BlockPos pos, int count, Random rng) {
        boolean any = false;
        for (int i = 0; i < count; i++) {
            int ox = pos.getX() + (i == 0 ? 0 : rng.nextInt(5) - 2);
            int oz = pos.getZ() + (i == 0 ? 0 : rng.nextInt(5) - 2);
            int fy = (i == 0) ? pos.getY() : findSafeFloor(world, ox, oz, pos.getY());
            if (fy < 0) continue;
            MobEntity mob = type.create(world);
            if (mob == null) continue;
            mob.refreshPositionAndAngles(ox + 0.5, fy, oz + 0.5, rng.nextFloat() * 360.0F, 0.0F);
            world.spawnEntity(mob);
            any = true;
        }
        return any;
    }

    private static boolean spawnAirGroup(ServerWorld world, EntityType<? extends MobEntity> type, BlockPos groundPos, int count, int minHeight, int maxHeight, Random rng) {
        boolean any = false;
        for (int i = 0; i < count; i++) {
            int ox = groundPos.getX() + rng.nextInt(7) - 3;
            int oz = groundPos.getZ() + rng.nextInt(7) - 3;
            int oy = groundPos.getY() + minHeight + rng.nextInt(Math.max(1, maxHeight - minHeight));
            if (oy > 128) oy = 118;
            BlockPos p = new BlockPos(ox, oy, oz);
            if (!isOpenSpace(world, p) || !isOpenSpace(world, p.up())) continue;
            MobEntity mob = type.create(world);
            if (mob == null) continue;
            mob.refreshPositionAndAngles(ox + 0.5, oy, oz + 0.5, rng.nextFloat() * 360.0F, 0.0F);
            world.spawnEntity(mob);
            any = true;
        }
        return any;
    }

    /**
     * Checks that a block position has no solid collision and no fluid
     * (allows ferns, corrupted roots, glowing mushrooms, and crystal clusters on the floor!).
     */
    private static boolean isOpenSpace(ServerWorld world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        return state.getCollisionShape(world, pos).isEmpty() && state.getFluidState().isEmpty();
    }

    private static int findSafeFloor(ServerWorld world, int x, int z, int refY) {
        int start = Math.min(106, Math.max(36, refY + 24));
        int end = Math.max(20, refY - 26);
        for (int y = start; y >= end; y--) {
            BlockPos pos = new BlockPos(x, y, z);
            BlockPos below = pos.down();
            if (isOpenSpace(world, pos)
                    && isOpenSpace(world, pos.up())
                    && world.getBlockState(below).isSolidBlock(world, below)) {
                int solid = 0;
                BlockPos[] neighbors = new BlockPos[]{below.north(), below.south(), below.east(), below.west()};
                for (BlockPos n : neighbors) {
                    if (world.isChunkLoaded(n.getX() >> 4, n.getZ() >> 4) && world.getBlockState(n).isSolidBlock(world, n)) {
                        solid++;
                    }
                }
                if (solid >= 2) return y;
            }
        }
        return -1;
    }

    private static boolean isGroundFauna(Entity e) {
        return e instanceof MidnightStagEntity
                || e instanceof CrystalBeetleEntity
                || e instanceof AshStriderEntity;
    }

    private static boolean isAerialFauna(Entity e) {
        return e instanceof SporeJellyEntity
                || e instanceof AbyssalFireflyEntity
                || e instanceof VoidMantaEntity
                || e instanceof EmberCrowEntity;
    }

    private static boolean isNewBiomePredator(Entity e) {
        return e instanceof CanopyWeaverEntity
                || e instanceof SporeLurkerEntity
                || e instanceof PrismWispEntity
                || e instanceof ObsidianHoundEntity
                || e instanceof MagmaCrawlerEntity
                || e instanceof CinderWraithEntity;
    }
}
