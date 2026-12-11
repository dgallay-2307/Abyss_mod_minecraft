package com.abyssalrealm.world.structure;

import com.abyssalrealm.AbyssalRealm;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.PersistentState;

import java.util.HashSet;
import java.util.Set;

/**
 * Automatically generates La Citadelle Engloutie and Le Colisée Astral
 * naturally across the Abyssal Realm cavern dimension using a deterministic region grid,
 * throttled to at most 1 dungeon near active players per check so high render distances
 * (e.g. 32 chunks) never backlog or freeze Save & Quit.
 */
public class DungeonSpawner {
    public static final int REGION_SIZE = 12; // 1 dungeon per 12x12 chunks (~192 blocks)
    private static final int TRIGGER_RADIUS_BLOCKS = 176; // ~11 chunks around player
    private static int tickCounter = 0;

    public static void register() {
        ServerTickEvents.END_WORLD_TICK.register(world -> {
            if (!world.getRegistryKey().equals(AbyssalRealm.ABYSSAL_REALM_WORLD_KEY)) {
                return;
            }
            if (++tickCounter < 20) {
                return;
            }
            tickCounter = 0;

            if (world.getPlayers().isEmpty() || !world.getServer().isRunning()) {
                return;
            }

            DungeonState state = DungeonState.get(world);
            // Generate at most 1 nearby ungenerated dungeon per second to keep ticks & shutdown instant
            for (ServerPlayerEntity player : world.getPlayers()) {
                int pChunkX = player.getChunkPos().x;
                int pChunkZ = player.getChunkPos().z;
                int baseRegX = Math.floorDiv(pChunkX, REGION_SIZE);
                int baseRegZ = Math.floorDiv(pChunkZ, REGION_SIZE);

                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        int regX = baseRegX + dx;
                        int regZ = baseRegZ + dz;
                        long regionKey = (((long) regX) << 32) ^ (regZ & 0xFFFFFFFFL);
                        if (state.isGenerated(regionKey)) {
                            continue;
                        }

                        ChunkPos target = getDungeonChunkForRegion(world.getSeed(), regX, regZ);
                        int worldX = target.getCenterX();
                        int worldZ = target.getCenterZ();
                        double distSq = player.squaredDistanceTo(worldX, player.getY(), worldZ);
                        if (distSq > (double) TRIGGER_RADIUS_BLOCKS * TRIGGER_RADIUS_BLOCKS) {
                            continue;
                        }
                        if (!world.isChunkLoaded(target.x, target.z)) {
                            continue;
                        }

                        if (state.tryMarkGenerated(regionKey)) {
                            boolean isCitadel = isCitadelRegion(regX, regZ);
                            int floorY = findCavernFloorY(world, worldX, worldZ);
                            BlockPos origin = new BlockPos(worldX, floorY, worldZ);
                            if (isCitadel) {
                                DungeonGenerator.generateSunkenCitadel(world, origin);
                                AbyssalRealm.LOGGER.info("Generated Grand Sunken Manor naturally at {}", origin);
                            } else {
                                DungeonGenerator.generateAstralColosseum(world, origin);
                                AbyssalRealm.LOGGER.info("Generated Astral Colosseum naturally at {}", origin);
                            }
                            return; // Only 1 dungeon per check!
                        }
                    }
                }
            }
        });
    }

    public static ChunkPos getDungeonChunkForRegion(long seed, int regX, int regZ) {
        long h = seed ^ (regX * 341873128712L) ^ (regZ * 132897987541L);
        h = (h ^ (h >>> 30)) * 0xbf58476d1ce4e5b9L;
        h = (h ^ (h >>> 27)) * 0x94d049bb133111ebL;
        h = h ^ (h >>> 31);
        int span = REGION_SIZE - 4;
        int offX = 2 + (int) Math.floorMod(h, span);
        int offZ = 2 + (int) Math.floorMod(h >>> 16, span);
        return new ChunkPos(regX * REGION_SIZE + offX, regZ * REGION_SIZE + offZ);
    }

    public static boolean isCitadelRegion(int regX, int regZ) {
        return Math.floorMod(regX + regZ, 2) == 0;
    }

    public static BlockPos findNearestDungeon(ServerWorld world, BlockPos from, boolean wantCitadel) {
        int baseRegX = Math.floorDiv(from.getX() >> 4, REGION_SIZE);
        int baseRegZ = Math.floorDiv(from.getZ() >> 4, REGION_SIZE);
        BlockPos best = null;
        double bestDistSq = Double.MAX_VALUE;
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                int rx = baseRegX + dx;
                int rz = baseRegZ + dz;
                if (isCitadelRegion(rx, rz) != wantCitadel) continue;
                ChunkPos cp = getDungeonChunkForRegion(world.getSeed(), rx, rz);
                int bx = cp.getCenterX();
                int bz = cp.getCenterZ();
                double dsq = from.getSquaredDistance(bx, from.getY(), bz);
                if (dsq < bestDistSq) {
                    bestDistSq = dsq;
                    best = new BlockPos(bx, 64, bz);
                }
            }
        }
        return best;
    }

    private static int findCavernFloorY(ServerWorld world, int x, int z) {
        for (int y = 115; y >= 28; y--) {
            BlockPos p = new BlockPos(x, y, z);
            if (!world.getBlockState(p).isAir()
                    && world.getBlockState(p).getFluidState().isEmpty()
                    && world.getBlockState(p.up()).isAir()
                    && world.getBlockState(p.up(4)).isAir()
                    && world.getBlockState(p.up(8)).isAir()) {
                return y;
            }
        }
        return 56;
    }

    private static class DungeonState extends PersistentState {
        private final Set<Long> generated = new HashSet<>();

        public static DungeonState get(ServerWorld world) {
            return world.getPersistentStateManager().getOrCreate(
                    DungeonState::fromNbt,
                    DungeonState::new,
                    "abyssalrealm_dungeons"
            );
        }

        public boolean isGenerated(long key) {
            return generated.contains(key);
        }

        public boolean tryMarkGenerated(long key) {
            if (generated.add(key)) {
                markDirty();
                return true;
            }
            return false;
        }

        public static DungeonState fromNbt(NbtCompound nbt) {
            DungeonState state = new DungeonState();
            for (long key : nbt.getLongArray("Regions")) {
                state.generated.add(key);
            }
            return state;
        }

        @Override
        public NbtCompound writeNbt(NbtCompound nbt) {
            long[] arr = new long[generated.size()];
            int i = 0;
            for (long key : generated) arr[i++] = key;
            nbt.putLongArray("Regions", arr);
            return nbt;
        }
    }
}
