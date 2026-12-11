package com.abyssalrealm.block;

import com.abyssalrealm.AbyssalRealm;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class AbyssalPortalBlock extends Block {
    public static final EnumProperty<Direction.Axis> AXIS = Properties.HORIZONTAL_AXIS;
    private static final VoxelShape X_SHAPE = Block.createCuboidShape(0.0, 0.0, 6.0, 16.0, 16.0, 10.0);
    private static final VoxelShape Z_SHAPE = Block.createCuboidShape(6.0, 0.0, 0.0, 10.0, 16.0, 16.0);
    private static final Map<UUID, Long> TELEPORT_COOLDOWNS = new ConcurrentHashMap<>();

    public AbyssalPortalBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(AXIS, Direction.Axis.X));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(AXIS);
    }

    @Override
    public boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
        return stateFrom.isOf(this) || super.isSideInvisible(state, stateFrom, direction);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return state.get(AXIS) == Direction.Axis.Z ? Z_SHAPE : X_SHAPE;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return VoxelShapes.empty();
    }

    @Override
    public void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        if (world.isClient() || entity.hasVehicle() || entity.hasPassengers() || !entity.canUsePortals()) {
            return;
        }

        if (entity instanceof ServerPlayerEntity player) {
            long now = System.currentTimeMillis();
            long lastTeleport = TELEPORT_COOLDOWNS.getOrDefault(player.getUuid(), 0L);
            if (now - lastTeleport < 4000L) {
                return;
            }

            ServerWorld currentWorld = (ServerWorld) world;
            ServerWorld targetWorld;
            if (currentWorld.getRegistryKey().equals(AbyssalRealm.ABYSSAL_REALM_WORLD_KEY)) {
                targetWorld = currentWorld.getServer().getWorld(World.OVERWORLD);
            } else {
                targetWorld = currentWorld.getServer().getWorld(AbyssalRealm.ABYSSAL_REALM_WORLD_KEY);
            }

            if (targetWorld == null) {
                return;
            }

            TELEPORT_COOLDOWNS.put(player.getUuid(), now);
            teleportPlayerToDimension(player, currentWorld, targetWorld);
        }
    }

    public static void teleportPlayerToDimension(ServerPlayerEntity player, ServerWorld fromWorld, ServerWorld toWorld) {
        BlockPos playerPos = player.getBlockPos();
        BlockPos targetPos = findOrCreatePortal(toWorld, playerPos);

        player.teleport(toWorld, targetPos.getX() + 0.5, targetPos.getY(), targetPos.getZ() + 0.5, player.getYaw(), player.getPitch());
        TELEPORT_COOLDOWNS.put(player.getUuid(), System.currentTimeMillis());

        toWorld.playSound(null, targetPos, SoundEvents.BLOCK_PORTAL_TRAVEL, SoundCategory.BLOCKS, 0.8F, 0.9F);
    }

    public static BlockPos findOrCreatePortal(ServerWorld world, BlockPos origin) {
        int originX = origin.getX();
        int originZ = origin.getZ();

        // 1. Check if a portal already exists nearby (radius 32)
        for (int dx = -32; dx <= 32; dx += 2) {
            for (int dz = -32; dz <= 32; dz += 2) {
                for (int y = world.getBottomY() + 10; y < world.getTopY() - 10; y++) {
                    BlockPos checkPos = new BlockPos(originX + dx, y, originZ + dz);
                    if (world.getBlockState(checkPos).isOf(ModBlocks.ABYSSAL_PORTAL)) {
                        // Return the lowest portal block (standing inside the frame, not inside the floor brick)
                        while (world.getBlockState(checkPos.down()).isOf(ModBlocks.ABYSSAL_PORTAL)) {
                            checkPos = checkPos.down();
                        }
                        return checkPos;
                    }
                }
            }
        }

        // 2. Otherwise, find a safe ground position (NEVER on the ceiling or upside-down trees!)
        BlockPos basePos = null;
        if (world.getRegistryKey().equals(AbyssalRealm.ABYSSAL_REALM_WORLD_KEY)) {
            basePos = findSafeCavernFloorForPortal(world, originX, originZ);
            if (basePos == null) {
                basePos = new BlockPos(originX, 48, originZ);
            }
        } else {
            int targetY = Math.max(world.getSeaLevel() + 1, world.getTopY(net.minecraft.world.Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, originX, originZ));
            basePos = new BlockPos(originX, targetY, originZ);
        }

        // Build a 4x5 Deepslate Bricks frame with portal blocks inside and a small platform
        for (int px = -2; px <= 3; px++) {
            for (int pz = -2; pz <= 2; pz++) {
                world.setBlockState(basePos.add(px, -1, pz), Blocks.DEEPSLATE_BRICKS.getDefaultState());
                for (int py = 0; py <= 4; py++) {
                    world.setBlockState(basePos.add(px, py, pz), Blocks.AIR.getDefaultState());
                }
            }
        }

        for (int x = 0; x <= 3; x++) {
            for (int y = 0; y <= 4; y++) {
                BlockPos framePos = basePos.add(x, y, 0);
                if (x == 0 || x == 3 || y == 0 || y == 4) {
                    world.setBlockState(framePos, Blocks.DEEPSLATE_BRICKS.getDefaultState());
                } else {
                    world.setBlockState(framePos, ModBlocks.ABYSSAL_PORTAL.getDefaultState().with(AXIS, Direction.Axis.X));
                }
            }
        }

        return basePos.add(1, 1, 1);
    }

    /**
     * Scans BOTTOM-UP (y=27..84) around (originX, originZ) for a real thick cavern floor
     * with at least 5 blocks of open cavern air above, explicitly ignoring leaves, logs,
     * vines and ceiling canopy blocks so portals NEVER spawn on upside-down ceiling trees.
     */
    private static BlockPos findSafeCavernFloorForPortal(ServerWorld world, int originX, int originZ) {
        int[] radii = new int[]{0, 4, 8, 12, 16, 20};
        for (int r : radii) {
            int step = r == 0 ? 1 : 4;
            for (int dx = -r; dx <= r; dx += step) {
                for (int dz = -r; dz <= r; dz += step) {
                    if (r > 0 && Math.abs(dx) != r && Math.abs(dz) != r) continue;
                    int cx = originX + dx;
                    int cz = originZ + dz;
                    // Bottom-up scan strictly in lower/mid cavern floor band (never ceiling y > 84)
                    for (int y = 27; y <= 84; y++) {
                        BlockPos floor = new BlockPos(cx, y, cz);
                        if (!isValidPortalGround(world, floor)) continue;
                        // Ensure thick ground underneath (not a floating tree branch or thin ceiling lip)
                        if (!isValidPortalGround(world, floor.down()) || !isValidPortalGround(world, floor.down(2))) {
                            continue;
                        }
                        // Ensure at least 5 blocks of open cavern air above the floor for the 4x5 portal
                        boolean enoughHeadroom = true;
                        for (int h = 1; h <= 5; h++) {
                            BlockPos up = floor.up(h);
                            BlockState upState = world.getBlockState(up);
                            if (!upState.getCollisionShape(world, up).isEmpty() || !upState.getFluidState().isEmpty()) {
                                enoughHeadroom = false;
                                break;
                            }
                        }
                        if (enoughHeadroom) {
                            return floor.up();
                        }
                    }
                }
            }
        }
        return null;
    }

    private static boolean isValidPortalGround(ServerWorld world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        if (!state.isSolidBlock(world, pos) || !state.getFluidState().isEmpty()) {
            return false;
        }
        // Never treat trees, leaves, logs, or hanging canopy blocks as cavern ground
        if (state.isOf(ModBlocks.BIOLUMINESCENT_LEAVES)
                || state.isOf(ModBlocks.SHADOW_WOOD_LOG)
                || state.isOf(ModBlocks.PETRIFIED_WOOD_LOG)
                || state.isOf(ModBlocks.HANGING_SPORE_VINES)
                || state.isIn(net.minecraft.registry.tag.BlockTags.LEAVES)
                || state.isIn(net.minecraft.registry.tag.BlockTags.LOGS)) {
            return false;
        }
        return true;
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        super.randomDisplayTick(state, world, pos, random);
        if (random.nextInt(3) == 0) {
            double x = pos.getX() + random.nextDouble();
            double y = pos.getY() + random.nextDouble();
            double z = pos.getZ() + random.nextDouble();
            world.addParticle(ParticleTypes.PORTAL, x, y, z, (random.nextDouble() - 0.5) * 0.5, (random.nextDouble() - 0.5) * 0.5, (random.nextDouble() - 0.5) * 0.5);
            if (random.nextInt(4) == 0) {
                world.addParticle(ParticleTypes.DRAGON_BREATH, x, y, z, 0.0, 0.02, 0.0);
            }
        }
        if (random.nextInt(100) == 0) {
            world.playSound(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, SoundEvents.BLOCK_PORTAL_AMBIENT, SoundCategory.BLOCKS, 0.5F, random.nextFloat() * 0.4F + 0.8F, false);
        }
    }
}
