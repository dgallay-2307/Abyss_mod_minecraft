package com.abyssalrealm.world.structure;

import com.abyssalrealm.block.HorizontalDecorBlock;
import com.abyssalrealm.block.ModBlocks;
import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.entity.RockColossusEntity;
import com.abyssalrealm.entity.boss.ForgedTitanBossEntity;
import com.abyssalrealm.entity.boss.VoidArchonBossEntity;
import com.abyssalrealm.item.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class DungeonGenerator {

    /**
     * Generates Donjon A: Le Grand Manoir Englouti de l'Archonte (35x47x22)
     * A majestic furnished Gothic Abyssal Manor with twin bell towers, stained-glass windows,
     * grand foyer & split staircase, furnished Banquet Hall (tables & chairs), Arcane Library
     * (bookshelves & study desks), upper gallery, and a double-height Cathedral Throne Room
     * featuring the 3D Void Throne and L'Archonte du Vide.
     */
    public static void generateSunkenCitadel(ServerWorld world, BlockPos origin) {
        final int halfW = 17; // total width 35 (-17..+17)
        final int length = 46; // total length 47 (0..46)
        final int wallH = 16;
        final int floor2Y = 8;

        BlockState citadel = ModBlocks.CITADEL_STONE.getDefaultState();
        BlockState bricks = Blocks.DEEPSLATE_BRICKS.getDefaultState();
        BlockState brickWall = Blocks.DEEPSLATE_BRICK_WALL.getDefaultState();
        BlockState voidRock = ModBlocks.VOID_ROCK.getDefaultState();
        BlockState shadowPlanks = ModBlocks.SHADOW_WOOD_PLANKS.getDefaultState();
        BlockState pillar = ModBlocks.CARVED_CITADEL_PILLAR.getDefaultState();
        BlockState glass = ModBlocks.ABYSSAL_STAINED_GLASS.getDefaultState();
        BlockState bookshelf = ModBlocks.SHADOW_WOOD_BOOKSHELF.getDefaultState();
        BlockState carpet = ModBlocks.ABYSSAL_CARPET.getDefaultState();
        BlockState chandelier = ModBlocks.VOID_CHANDELIER.getDefaultState();
        BlockState brazier = ModBlocks.ABYSSAL_BRAZIER.getDefaultState();
        BlockState table = ModBlocks.SHADOW_WOOD_TABLE.getDefaultState();
        BlockState crystalBlock = ModBlocks.PURPLE_CRYSTAL_BLOCK.getDefaultState();
        BlockState crystalPillar = ModBlocks.PURPLE_CRYSTAL_PILLAR.getDefaultState();
        BlockState astralCrystal = ModBlocks.ASTRAL_CRYSTAL_BLOCK.getDefaultState();
        BlockState air = Blocks.AIR.getDefaultState();

        // 1. Excavate generous cavern clearing around the Manor + solid stone foundation underneath
        for (int x = -halfW - 3; x <= halfW + 3; x++) {
            for (int z = -4; z <= length + 3; z++) {
                // Solid foundation pedestal below y=0
                if (x >= -halfW - 1 && x <= halfW + 1 && z >= -2 && z <= length + 1) {
                    for (int fy = -1; fy >= -6; fy--) {
                        BlockPos fp = origin.add(x, fy, z);
                        if (world.getBlockState(fp).isAir() || !world.getBlockState(fp).getFluidState().isEmpty()) {
                            world.setBlockState(fp, (fy == -1) ? citadel : voidRock, 2);
                        }
                    }
                }
                // Clear open space for walls, towers, and pitched Gothic roof
                for (int y = 0; y <= wallH + 9; y++) {
                    world.setBlockState(origin.add(x, y, z), air, 2);
                }
            }
        }

        // 2. Ground Floor (y=0) ornate checkered floor & courtyard approach
        for (int x = -halfW; x <= halfW; x++) {
            for (int z = -2; z <= length; z++) {
                BlockState floorMat;
                if (z < 0) {
                    floorMat = (Math.abs(x) <= 4) ? citadel : bricks;
                } else if (Math.abs(x) >= 7 && z < 27) {
                    // Warm dark shadow-wood parquet in Banquet Hall & Library wings!
                    floorMat = ((x + z) % 2 == 0) ? shadowPlanks : bricks;
                } else {
                    floorMat = ((x + z) % 2 == 0) ? citadel : voidRock;
                }
                world.setBlockState(origin.add(x, 0, z), floorMat, 2);
            }
        }

        // 3. Exterior Gothic Walls with Carved Citadel Pillar Buttresses & Stained-Glass Windows
        for (int x = -halfW; x <= halfW; x++) {
            for (int z = 0; z <= length; z++) {
                boolean onFrontBack = (z == 0 || z == length);
                boolean onSide = (x == -halfW || x == halfW);
                if (!onFrontBack && !onSide) continue;

                boolean buttress = (onSide && z % 4 == 0) || (onFrontBack && Math.abs(x) % 4 == 0);
                for (int y = 1; y <= wallH; y++) {
                    // Grand Arched Front Entrance Portico (z == 0, x in -3..3, y in 1..6)
                    if (z == 0 && Math.abs(x) <= 3) {
                        int archTop = (Math.abs(x) <= 1) ? 7 : (Math.abs(x) == 2 ? 6 : 5);
                        if (y < archTop) continue;
                    }
                    // Tall Arched Stained-Glass Lancet Windows on side walls
                    boolean sideWindow = onSide && !buttress && (z % 4 == 2) && ((y >= 3 && y <= 6) || (y >= 10 && y <= 14));
                    // Front facade upper windows
                    boolean frontWindow = (z == 0) && !buttress && Math.abs(x) >= 6 && Math.abs(x) <= 12 && (y >= 10 && y <= 13);
                    // Monumental Cathedral Stained-Glass Rose Window behind the Throne (z == length)
                    boolean rearRose = (z == length) && Math.abs(x) <= 6 && (y >= 7 && y <= 14)
                            && (Math.abs(x) + Math.abs(y - 10.5) <= 6.5);

                    if (sideWindow || frontWindow || rearRose) {
                        world.setBlockState(origin.add(x, y, z), glass, 2);
                    } else if (buttress) {
                        world.setBlockState(origin.add(x, y, z), (y == wallH) ? citadel : pillar, 2);
                    } else if (y == floor2Y || y == wallH) {
                        world.setBlockState(origin.add(x, y, z), citadel, 2);
                    } else {
                        world.setBlockState(origin.add(x, y, z), bricks, 2);
                    }
                }
            }
        }

        // 4. Steep Pitched Gothic Roof (rising from y=wallH at x=±17 to ridge at x=0, y=wallH+7)
        for (int z = -1; z <= length + 1; z++) {
            for (int step = 0; step <= 7; step++) {
                int rx = halfW + 1 - step * 2;
                int ry = wallH + step;
                if (rx < 0) rx = 0;
                for (int dx = 0; dx < 2; dx++) {
                    int px = Math.max(0, rx - dx);
                    BlockState roofMat = (z == -1 || z == 0 || z == length || z == length + 1 || step == 7) ? citadel : shadowPlanks;
                    world.setBlockState(origin.add(px, ry, z), roofMat, 2);
                    world.setBlockState(origin.add(-px, ry, z), roofMat, 2);
                }
                // Fill Gothic gable triangles at front (z=0) and back (z=length)
                if (z == 0 || z == length) {
                    for (int gx = -(rx - 2); gx <= (rx - 2); gx++) {
                        boolean gableWin = (Math.abs(gx) <= 2 && ry >= wallH + 1 && ry <= wallH + 4);
                        world.setBlockState(origin.add(gx, ry, z), gableWin ? glass : bricks, 2);
                    }
                }
            }
            // Roof ridge crest
            world.setBlockState(origin.add(0, wallH + 7, z), (z % 4 == 0) ? crystalPillar : citadel, 2);
        }

        // 5. Twin Front Gothic Bell Towers (flanking the Manor facade at x = ±16, z = 0..4, height = 22)
        for (int sign : new int[]{-1, 1}) {
            int tx0 = sign * 16;
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -1; dz <= 3; dz++) {
                    boolean corner = (Math.abs(dx) == 2 && (dz == -1 || dz == 3));
                    boolean edge = (Math.abs(dx) == 2 || dz == -1 || dz == 3);
                    for (int y = 1; y <= wallH + 5; y++) {
                        BlockPos tp = origin.add(tx0 + dx, y, dz);
                        if (corner) {
                            world.setBlockState(tp, pillar, 2);
                        } else if (edge) {
                            boolean belfry = (y >= wallH + 1 && y <= wallH + 3 && (dx == 0 || dz == 1));
                            world.setBlockState(tp, belfry ? glass : citadel, 2);
                        }
                    }
                    // Tower roof & crenellations
                    BlockPos top = origin.add(tx0 + dx, wallH + 6, dz);
                    world.setBlockState(top, citadel, 2);
                    if (edge) {
                        world.setBlockState(top.up(), corner ? crystalPillar : brickWall, 2);
                        if (corner) world.setBlockState(top.up(2), astralCrystal, 2);
                    }
                }
            }
            world.setBlockState(origin.add(tx0, wallH + 7, 1), brazier, 2);
        }

        // 6. Second Floor Deck (y = floor2Y, ONLY for Manor front wings z = 1..26; Throne Room z = 27..45 stays FULL DOUBLE HEIGHT!)
        for (int x = -halfW + 1; x <= halfW - 1; x++) {
            for (int z = 1; z <= 26; z++) {
                // Leave central grand foyer atrium open (x in -5..5, z in 4..18) for dramatic double-height hall!
                if (Math.abs(x) <= 5 && z >= 4 && z <= 18) continue;
                world.setBlockState(origin.add(x, floor2Y, z), ((x + z) % 2 == 0) ? shadowPlanks : bricks, 2);
            }
        }
        // Balustrades overlooking the central Foyer Atrium & Throne Room Gallery
        for (int z = 4; z <= 18; z++) {
            world.setBlockState(origin.add(-6, floor2Y + 1, z), brickWall, 2);
            world.setBlockState(origin.add(6, floor2Y + 1, z), brickWall, 2);
        }
        for (int x = -6; x <= 6; x++) {
            world.setBlockState(origin.add(x, floor2Y + 1, 3), brickWall, 2);
            if (Math.abs(x) > 2) {
                world.setBlockState(origin.add(x, floor2Y + 1, 19), brickWall, 2);
            }
        }
        for (int x = -halfW + 1; x <= halfW - 1; x++) {
            world.setBlockState(origin.add(x, floor2Y + 1, 26), (Math.abs(x) % 4 == 0) ? pillar : brickWall, 2);
        }

        // 7. Interior Wing Dividing Walls (Ground Floor: Banquet Hall x <= -7, Foyer -6..6, Arcane Library x >= 7)
        for (int z = 1; z <= 26; z++) {
            for (int y = 1; y < floor2Y; y++) {
                // Wide arched doorways into West Banquet Hall & East Library (z in 9..13, y in 1..4)
                boolean door = (z >= 9 && z <= 13 && y <= 4);
                if (!door) {
                    world.setBlockState(origin.add(-7, y, z), (z % 4 == 0) ? pillar : bricks, 2);
                    world.setBlockState(origin.add(7, y, z), (z % 4 == 0) ? pillar : bricks, 2);
                }
            }
        }

        // 8. Grand Throne Room Archway Wall (z == 27) with massive 9-wide, 8-tall cathedral entrance arch!
        for (int x = -halfW + 1; x <= halfW - 1; x++) {
            for (int y = 1; y < wallH; y++) {
                boolean grandArch = (Math.abs(x) <= 4 && y <= 8);
                if (grandArch) continue;
                world.setBlockState(origin.add(x, y, 27), (Math.abs(x) == 5 || Math.abs(x) % 5 == 0) ? pillar : citadel, 2);
            }
        }

        // 9. Grand Staircase from Foyer (z = 11..18) up to Upper Gallery (y = 1..8)
        BlockState northStairs = Blocks.DEEPSLATE_BRICK_STAIRS.getDefaultState().with(StairsBlock.FACING, Direction.SOUTH);
        for (int step = 0; step < floor2Y; step++) {
            int sy = 1 + step;
            int sz = 12 + step;
            for (int sx = -2; sx <= 2; sx++) {
                world.setBlockState(origin.add(sx, sy, sz), northStairs, 2);
                for (int fy = 1; fy < sy; fy++) {
                    world.setBlockState(origin.add(sx, fy, sz), citadel, 2);
                }
            }
        }

        // 10. FURNISHING — GRAND FOYER & FRONT PORTICO
        // Royal Abyssal Carpet runner from front door to staircase and into Throne Room
        for (int z = -1; z <= 11; z++) {
            for (int x = -1; x <= 1; x++) {
                world.setBlockState(origin.add(x, 1, z), carpet, 2);
            }
        }
        // Entrance braziers & banners
        world.setBlockState(origin.add(-4, 1, -1), brazier, 2);
        world.setBlockState(origin.add(4, 1, -1), brazier, 2);
        world.setBlockState(origin.add(-5, 1, 4), brazier, 2);
        world.setBlockState(origin.add(5, 1, 4), brazier, 2);
        world.setBlockState(origin.add(-6, 5, 6), ModBlocks.VOID_BANNER_BLOCK.getDefaultState().with(HorizontalDecorBlock.FACING, Direction.EAST), 2);
        world.setBlockState(origin.add(6, 5, 6), ModBlocks.VOID_BANNER_BLOCK.getDefaultState().with(HorizontalDecorBlock.FACING, Direction.WEST), 2);
        // Hanging Void Chandeliers in Grand Foyer Atrium!
        world.setBlockState(origin.add(0, wallH - 2, 7), chandelier, 2);
        world.setBlockState(origin.add(0, wallH - 2, 15), chandelier, 2);

        // 11. FURNISHING — WEST WING: GOTHIC BANQUET HALL (x = -16..-8, z = 2..25)
        for (int z = 5; z <= 21; z++) {
            world.setBlockState(origin.add(-12, 1, z), table, 2);
            if (z % 2 == 1) {
                world.setBlockState(origin.add(-14, 1, z), ModBlocks.SHADOW_WOOD_CHAIR.getDefaultState().with(HorizontalDecorBlock.FACING, Direction.EAST), 2);
                world.setBlockState(origin.add(-10, 1, z), ModBlocks.SHADOW_WOOD_CHAIR.getDefaultState().with(HorizontalDecorBlock.FACING, Direction.WEST), 2);
            }
        }
        // Banquet Hall lighting, hearth braziers, wall banners & trapped chest
        world.setBlockState(origin.add(-12, floor2Y - 1, 7), chandelier, 2);
        world.setBlockState(origin.add(-12, floor2Y - 1, 14), chandelier, 2);
        world.setBlockState(origin.add(-12, floor2Y - 1, 20), chandelier, 2);
        world.setBlockState(origin.add(-15, 1, 3), brazier, 2);
        world.setBlockState(origin.add(-15, 1, 23), brazier, 2);
        world.setBlockState(origin.add(-16, 4, 8), ModBlocks.VOID_BANNER_BLOCK.getDefaultState().with(HorizontalDecorBlock.FACING, Direction.EAST), 2);
        world.setBlockState(origin.add(-16, 4, 16), ModBlocks.VOID_BANNER_BLOCK.getDefaultState().with(HorizontalDecorBlock.FACING, Direction.EAST), 2);
        placeTrappedChest(world, origin.add(-15, 1, 13));

        // 12. FURNISHING — EAST WING: ARCANE LIBRARY (x = 8..16, z = 2..25)
        // Tall floor-to-ceiling Shadow Wood Bookshelf alcoves!
        for (int z = 3; z <= 23; z += 4) {
            for (int bx = 13; bx <= 16; bx++) {
                for (int y = 1; y <= 5; y++) {
                    world.setBlockState(origin.add(bx, y, z), bookshelf, 2);
                }
            }
        }
        // Back wall bookshelves
        for (int bx = 9; bx <= 15; bx++) {
            for (int y = 1; y <= 5; y++) {
                world.setBlockState(origin.add(bx, y, 25), bookshelf, 2);
            }
        }
        // Arcane study desks, chairs, glowing crystal specimens & chandeliers
        for (int z : new int[]{6, 14, 21}) {
            world.setBlockState(origin.add(10, 1, z), table, 2);
            world.setBlockState(origin.add(10, 2, z), ModBlocks.AMETHYST_CRYSTAL_CLUSTER.getDefaultState(), 2);
            world.setBlockState(origin.add(9, 1, z), ModBlocks.SHADOW_WOOD_CHAIR.getDefaultState().with(HorizontalDecorBlock.FACING, Direction.EAST), 2);
            world.setBlockState(origin.add(11, floor2Y - 1, z), chandelier, 2);
        }
        world.setBlockState(origin.add(9, 1, 2), brazier, 2);
        placeTrappedChest(world, origin.add(15, 1, 17));

        // 13. FURNISHING — SECOND FLOOR GALLERY & STUDY ROOMS (y = floor2Y + 1)
        for (int x : new int[]{-12, 12}) {
            for (int z : new int[]{6, 14, 22}) {
                world.setBlockState(origin.add(x, wallH - 1, z), chandelier, 2);
                world.setBlockState(origin.add(x, floor2Y + 1, z), carpet, 2);
            }
            world.setBlockState(origin.add(x, floor2Y + 1, 24), table, 2);
            world.setBlockState(origin.add(x + (x < 0 ? 1 : -1), floor2Y + 1, 24), ModBlocks.SHADOW_WOOD_CHAIR.getDefaultState().with(HorizontalDecorBlock.FACING, Direction.NORTH), 2);
            placeManorChest(world, origin.add(x, floor2Y + 1, 2));
        }

        // 14. GRAND CATHEDRAL THRONE ROOM (z = 28..45, DOUBLE HEIGHT y = 1..18!)
        // Royal 5-wide Abyssal Carpet aisle straight to the Sovereign Dais
        for (int z = 27; z <= 39; z++) {
            for (int x = -2; x <= 2; x++) {
                world.setBlockState(origin.add(x, 1, z), carpet, 2);
            }
        }
        // Twin colonnades of Carved Citadel Pillars + Abyssal Braziers + Eclipse Banners + Hanging Chandeliers!
        for (int z : new int[]{31, 35, 39}) {
            for (int sign : new int[]{-1, 1}) {
                for (int y = 1; y <= wallH - 1; y++) {
                    world.setBlockState(origin.add(sign * 9, y, z), pillar, 2);
                }
                world.setBlockState(origin.add(sign * 6, 1, z), brazier, 2);
                world.setBlockState(origin.add(sign * 8, 6, z), ModBlocks.VOID_BANNER_BLOCK.getDefaultState()
                        .with(HorizontalDecorBlock.FACING, sign < 0 ? Direction.EAST : Direction.WEST), 2);
            }
            world.setBlockState(origin.add(0, wallH - 2, z), chandelier, 2);
            world.setBlockState(origin.add(-12, wallH - 2, z), chandelier, 2);
            world.setBlockState(origin.add(12, wallH - 2, z), chandelier, 2);
        }

        // Stepped Sovereign Dais at rear of Throne Room (z = 40..44)
        for (int tx = -5; tx <= 5; tx++) {
            for (int tz = 40; tz <= 44; tz++) {
                world.setBlockState(origin.add(tx, 1, tz), (Math.abs(tx) == 5 || tz == 40) ? citadel : crystalBlock, 2);
            }
        }
        for (int tx = -3; tx <= 3; tx++) {
            for (int tz = 41; tz <= 44; tz++) {
                world.setBlockState(origin.add(tx, 2, tz), (Math.abs(tx) <= 1) ? crystalBlock : citadel, 2);
            }
        }
        // Monumental 3D Void Sovereign Throne facing down the nave (NORTH) + flanking crystal pillars & banners!
        world.setBlockState(origin.add(0, 3, 43), ModBlocks.ABYSSAL_THRONE.getDefaultState().with(HorizontalDecorBlock.FACING, Direction.NORTH), 2);
        for (int sign : new int[]{-1, 1}) {
            world.setBlockState(origin.add(sign * 3, 3, 43), crystalPillar, 2);
            world.setBlockState(origin.add(sign * 3, 4, 43), crystalPillar, 2);
            world.setBlockState(origin.add(sign * 3, 5, 43), astralCrystal, 2);
            world.setBlockState(origin.add(sign * 5, 2, 42), brazier, 2);
            world.setBlockState(origin.add(sign * 2, 6, 45), ModBlocks.VOID_BANNER_BLOCK.getDefaultState().with(HorizontalDecorBlock.FACING, Direction.NORTH), 2);
        }

        // 15. Spawn Royal Guards (Rock Colossi) & Boss (L'Archonte du Vide) — all allied & persistent!
        RockColossusEntity guard1 = new RockColossusEntity(ModEntities.ROCK_COLOSSUS, world);
        guard1.setPersistent();
        guard1.refreshPositionAndAngles(origin.getX() - 4.5, origin.getY() + 1.0, origin.getZ() + 29.5, 180.0F, 0.0F);
        world.spawnEntity(guard1);

        RockColossusEntity guard2 = new RockColossusEntity(ModEntities.ROCK_COLOSSUS, world);
        guard2.setPersistent();
        guard2.refreshPositionAndAngles(origin.getX() + 4.5, origin.getY() + 1.0, origin.getZ() + 29.5, 180.0F, 0.0F);
        world.spawnEntity(guard2);

        VoidArchonBossEntity boss = new VoidArchonBossEntity(ModEntities.VOID_ARCHON, world);
        boss.setPersistent();
        boss.refreshPositionAndAngles(origin.getX() + 0.5, origin.getY() + 1.0, origin.getZ() + 36.5, 180.0F, 0.0F);
        world.spawnEntity(boss);
    }

    private static void placeManorChest(ServerWorld world, BlockPos pos) {
        world.setBlockState(pos, Blocks.CHEST.getDefaultState(), 3);
        if (world.getBlockEntity(pos) instanceof ChestBlockEntity chest) {
            chest.setStack(0, new ItemStack(ModItems.RAW_AETHERIUM, 3));
            chest.setStack(1, new ItemStack(Items.DIAMOND, 4));
            chest.setStack(2, new ItemStack(Items.GOLDEN_APPLE, 2));
            chest.setStack(3, new ItemStack(Items.ENCHANTED_BOOK, 1));
            chest.setStack(4, new ItemStack(Items.EXPERIENCE_BOTTLE, 10));
        }
    }

    private static void placeTrappedChest(ServerWorld world, BlockPos pos) {
        world.setBlockState(pos, Blocks.TRAPPED_CHEST.getDefaultState());
        world.setBlockState(pos.down(), Blocks.TNT.getDefaultState());

        if (world.getBlockEntity(pos) instanceof ChestBlockEntity chest) {
            chest.setStack(0, new ItemStack(Items.DIAMOND, 3));
            chest.setStack(1, new ItemStack(ModItems.RAW_AETHERIUM, 2));
            chest.setStack(2, new ItemStack(Items.GOLDEN_APPLE, 1));
            chest.setStack(3, new ItemStack(Items.IRON_INGOT, 8));
        }
    }

    /**
     * Generates Donjon B: Le Grand Colisée Astral
     * A monumental 65x65x22 Roman-Abyssal amphitheater with tiered seating,
     * 4 grand vaulted entrance archways, a two-story arched outer colonnade,
     * 4 towering Astral Crystal corner watchtowers with loot, and a grand Forge Altar
     * where Le Titan Forgé awaits.
     */
    public static void generateAstralColosseum(ServerWorld world, BlockPos center) {
        final int arenaRadius = 21;
        final int outerRadius = 32;
        final int wallHeight = 19;

        BlockState voidRock = ModBlocks.VOID_ROCK.getDefaultState();
        BlockState voidCobble = ModBlocks.VOID_COBBLESTONE.getDefaultState();
        BlockState citadel = ModBlocks.CITADEL_STONE.getDefaultState();
        BlockState bricks = Blocks.DEEPSLATE_BRICKS.getDefaultState();
        BlockState brickWall = Blocks.DEEPSLATE_BRICK_WALL.getDefaultState();
        BlockState crystalBlock = ModBlocks.PURPLE_CRYSTAL_BLOCK.getDefaultState();
        BlockState crystalPillar = ModBlocks.PURPLE_CRYSTAL_PILLAR.getDefaultState();
        BlockState astralCrystal = ModBlocks.ASTRAL_CRYSTAL_BLOCK.getDefaultState();
        BlockState purpleMagma = ModBlocks.PURPLE_MAGMA_BLOCK.getDefaultState();
        BlockState air = Blocks.AIR.getDefaultState();

        // 1. Excavate grand open-air colosseum bowl + solid foundation pedestal underneath
        for (int x = -outerRadius - 2; x <= outerRadius + 2; x++) {
            for (int z = -outerRadius - 2; z <= outerRadius + 2; z++) {
                double dist = Math.sqrt(x * x + z * z);
                if (dist > outerRadius + 2.0) continue;

                // Solid foundation skirt underneath so it never floats awkwardly over cliffs
                if (dist <= outerRadius + 0.5) {
                    for (int fy = -1; fy >= -6; fy--) {
                        BlockPos fp = center.add(x, fy, z);
                        if (world.getBlockState(fp).isAir() || !world.getBlockState(fp).getFluidState().isEmpty()) {
                            world.setBlockState(fp, (fy == -1) ? citadel : voidRock, 2);
                        }
                    }
                }

                // Clear dramatic sky-open dome above the entire arena
                int clearH = (dist <= arenaRadius + 2) ? 26 : 24;
                for (int y = 1; y <= clearH; y++) {
                    world.setBlockState(center.add(x, y, z), air, 2);
                }

                // Arena floor mosaic (dist <= arenaRadius)
                if (dist <= arenaRadius) {
                    BlockPos floorPos = center.add(x, 0, z);
                    boolean onCardinal = (Math.abs(x) <= 2 || Math.abs(z) <= 2);
                    boolean onDiag = Math.abs(Math.abs(x) - Math.abs(z)) <= 1;
                    if (Math.abs(dist - 10.0) < 0.85 || Math.abs(dist - 18.0) < 0.85) {
                        world.setBlockState(floorPos, crystalBlock, 2);
                    } else if (onCardinal || onDiag) {
                        world.setBlockState(floorPos, citadel, 2);
                    } else if (((x + z) & 3) == 0) {
                        world.setBlockState(floorPos, voidCobble, 2);
                    } else {
                        world.setBlockState(floorPos, voidRock, 2);
                    }
                    // Decorative recessed magma glow accents along the outer floor ring
                    if (Math.abs(dist - 14.0) < 0.7 && (Math.abs(x) == 10 || Math.abs(z) == 10)) {
                        world.setBlockState(floorPos, purpleMagma, 2);
                    }
                } else if (dist <= outerRadius) {
                    world.setBlockState(center.add(x, 0, z), citadel, 2);
                }
            }
        }

        // 2. Stepped Roman Amphitheater Grandstands (radius 21..29) + Monumental Arched Outer Wall (radius 29..32)
        for (int x = -outerRadius; x <= outerRadius; x++) {
            for (int z = -outerRadius; z <= outerRadius; z++) {
                double dist = Math.sqrt(x * x + z * z);
                if (dist <= arenaRadius || dist > outerRadius) continue;

                // 4 Grand Vaulted Entrance Archways on N, S, E, W (width 7 blocks, arch height 9)
                boolean isEntranceAxis = (Math.abs(x) <= 3 && Math.abs(z) > arenaRadius)
                        || (Math.abs(z) <= 3 && Math.abs(x) > arenaRadius);
                int gateOffset = Math.min(Math.abs(x), Math.abs(z));

                // Tiered Amphitheater Seating (radius 21..29)
                if (dist <= 29.0) {
                    int tierHeight = 2 + (int) Math.floor((dist - arenaRadius) * 1.05);
                    if (isEntranceAxis) {
                        // Vaulted tunnel ceiling over entrance passage (clear y = 1..7, arched roof above)
                        int archClear = (gateOffset <= 1) ? 8 : (gateOffset == 2 ? 7 : 6);
                        for (int y = archClear; y <= Math.max(archClear + 2, tierHeight); y++) {
                            world.setBlockState(center.add(x, y, z), citadel, 2);
                        }
                        // Glowing crystal trim framing the grand entrance edges
                        if (gateOffset == 3 && ((int) Math.round(dist)) % 3 == 0) {
                            for (int y = 1; y <= 6; y++) {
                                world.setBlockState(center.add(x, y, z), crystalPillar, 2);
                            }
                        }
                    } else {
                        for (int y = 1; y <= tierHeight; y++) {
                            BlockState mat = (y == tierHeight) ? ((tierHeight % 2 == 0) ? bricks : citadel) : voidRock;
                            world.setBlockState(center.add(x, y, z), mat, 2);
                        }
                        // Arena inner parapet wall at radius ~21.5
                        if (dist < arenaRadius + 1.2) {
                            world.setBlockState(center.add(x, 3, z), brickWall, 2);
                        }
                    }
                } else {
                    // Monumental Outer Colosseum Facade (radius 29..32, height 19, two-story Roman arches!)
                    double angle = Math.atan2(z, x); // -PI..PI
                    double sector = ((angle + Math.PI) / (2.0 * Math.PI)) * 24.0; // 24 grand bays around perimeter
                    double inBay = sector - Math.floor(sector); // 0..1 within each arch bay
                    boolean isPillar = (inBay < 0.24 || inBay > 0.76);

                    for (int y = 1; y <= wallHeight; y++) {
                        if (isEntranceAxis && y <= 8 && gateOffset <= 2) {
                            continue; // Open grand portal gateway
                        }
                        boolean lowerArchWindow = (!isPillar && y >= 4 && y <= 9);
                        boolean upperArchWindow = (!isPillar && y >= 12 && y <= 16);
                        // Round off arch tops
                        if ((y == 9 || y == 16) && (inBay < 0.34 || inBay > 0.66)) {
                            lowerArchWindow = false;
                            upperArchWindow = false;
                        }
                        if (lowerArchWindow || upperArchWindow) {
                            continue;
                        }

                        BlockState mat;
                        if (y == 10 || y == 11 || y == wallHeight) {
                            mat = citadel; // Horizontal cornice bands
                        } else if (isPillar && dist > 30.8 && (y % 4 == 0)) {
                            mat = crystalPillar; // Glowing vertical crystal accents on exterior columns
                        } else {
                            mat = isPillar ? citadel : bricks;
                        }
                        world.setBlockState(center.add(x, y, z), mat, 2);
                    }

                    // Crenellated upper crown & glowing Astral sconces around the top rim!
                    if (dist > 30.2) {
                        if (isPillar) {
                            world.setBlockState(center.add(x, wallHeight + 1, z), crystalPillar, 2);
                            world.setBlockState(center.add(x, wallHeight + 2, z), astralCrystal, 2);
                        } else {
                            world.setBlockState(center.add(x, wallHeight + 1, z), brickWall, 2);
                        }
                    }
                }
            }
        }

        // 3. The 4 Monumental Corner Watchtowers (NE, NW, SE, SW at distance 25, height 22!)
        int diag = 18; // sqrt(18^2 + 18^2) ≈ 25.4
        buildGuardTower(world, center.add(diag, 0, diag));
        buildGuardTower(world, center.add(-diag, 0, diag));
        buildGuardTower(world, center.add(diag, 0, -diag));
        buildGuardTower(world, center.add(-diag, 0, -diag));

        // 4. Grand Central Forge Altar (stepped octagonal dais + 4 crystal obelisks + Abyssal Core shrine!)
        for (int x = -5; x <= 5; x++) {
            for (int z = -5; z <= 5; z++) {
                int manh = Math.abs(x) + Math.abs(z);
                if (manh <= 7) {
                    world.setBlockState(center.add(x, 1, z), (manh == 7) ? citadel : bricks, 2);
                }
                if (manh <= 4) {
                    world.setBlockState(center.add(x, 2, z), (Math.abs(x) == 2 || Math.abs(z) == 2) ? purpleMagma : crystalBlock, 2);
                }
            }
        }
        world.setBlockState(center.add(0, 3, 0), ModBlocks.ABYSSAL_CORE_BLOCK.getDefaultState(), 2);
        // 4 Altar Crystal Obelisks flanking the central shrine
        int[][] obelisks = {{4, 4}, {-4, 4}, {4, -4}, {-4, -4}};
        for (int[] ob : obelisks) {
            world.setBlockState(center.add(ob[0], 1, ob[1]), citadel, 2);
            world.setBlockState(center.add(ob[0], 2, ob[1]), crystalPillar, 2);
            world.setBlockState(center.add(ob[0], 3, ob[1]), crystalPillar, 2);
            world.setBlockState(center.add(ob[0], 4, ob[1]), astralCrystal, 2);
        }

        // 5. Spawn Boss: Le Titan Forgé (persistent, guarding the grand altar!)
        ForgedTitanBossEntity titan = new ForgedTitanBossEntity(ModEntities.FORGED_TITAN, world);
        titan.setPersistent();
        titan.refreshPositionAndAngles(center.getX() + 0.5, center.getY() + 4.0, center.getZ() + 0.5, 0.0F, 0.0F);
        world.spawnEntity(titan);
    }

    private static void buildGuardTower(ServerWorld world, BlockPos base) {
        int towerHeight = 19;
        BlockState citadel = ModBlocks.CITADEL_STONE.getDefaultState();
        BlockState towerBrick = Blocks.DEEPSLATE_BRICKS.getDefaultState();
        BlockState pillar = ModBlocks.PURPLE_CRYSTAL_PILLAR.getDefaultState();

        // Grand 5x5 Watchtower shaft with reinforced citadel corners and interior ladder
        for (int y = 1; y <= towerHeight; y++) {
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    BlockPos p = base.add(dx, y, dz);
                    boolean corner = (Math.abs(dx) == 2 && Math.abs(dz) == 2);
                    boolean edge = (Math.abs(dx) == 2 || Math.abs(dz) == 2);
                    if (corner) {
                        world.setBlockState(p, (y % 5 == 0) ? pillar : citadel, 2);
                    } else if (edge) {
                        // Doorway at base facing center
                        if (y <= 3 && (dx == 0 || dz == 0)) {
                            world.setBlockState(p, Blocks.AIR.getDefaultState(), 2);
                        } else {
                            world.setBlockState(p, towerBrick, 2);
                        }
                    } else if (dx == 0 && dz == 0) {
                        world.setBlockState(p, Blocks.LADDER.getDefaultState(), 2);
                    } else {
                        world.setBlockState(p, Blocks.AIR.getDefaultState(), 2);
                    }
                }
            }
        }

        // Wide 7x7 Crenellated Battlement Platform at top
        BlockPos topPlatform = base.up(towerHeight + 1);
        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                if (Math.abs(dx) == 3 && Math.abs(dz) == 3) continue; // Chamfered octagonal corners
                world.setBlockState(topPlatform.add(dx, 0, dz), citadel, 2);
                boolean rim = (Math.abs(dx) == 3 || Math.abs(dz) == 3);
                if (rim) {
                    world.setBlockState(topPlatform.add(dx, 1, dz), Blocks.DEEPSLATE_BRICK_WALL.getDefaultState(), 2);
                    if ((dx + dz) % 2 == 0) {
                        world.setBlockState(topPlatform.add(dx, 2, dz), Blocks.SOUL_LANTERN.getDefaultState(), 2);
                    }
                }
            }
        }

        // Tall Astral Crystal Beacon Spire at center of tower top
        world.setBlockState(topPlatform.up(), citadel, 2);
        world.setBlockState(topPlatform.up(2), pillar, 2);
        world.setBlockState(topPlatform.up(3), pillar, 2);
        world.setBlockState(topPlatform.up(4), ModBlocks.ASTRAL_CRYSTAL_BLOCK.getDefaultState(), 2);
        world.setBlockState(topPlatform.add(1, 1, 1), ModBlocks.AMETHYST_CRYSTAL_CLUSTER.getDefaultState(), 2);
        world.setBlockState(topPlatform.add(-1, 1, -1), ModBlocks.AMETHYST_CRYSTAL_CLUSTER.getDefaultState(), 2);

        // Rich Champion Loot Chest on top platform
        BlockPos chestPos = topPlatform.add(2, 1, 0);
        world.setBlockState(chestPos, Blocks.CHEST.getDefaultState(), 3);
        if (world.getBlockEntity(chestPos) instanceof ChestBlockEntity chest) {
            chest.setStack(0, new ItemStack(ModItems.RAW_AETHERIUM, 3));
            chest.setStack(1, new ItemStack(Items.DIAMOND, 4));
            chest.setStack(2, new ItemStack(Items.GOLDEN_APPLE, 2));
            chest.setStack(3, new ItemStack(Items.ENDER_PEARL, 6));
            chest.setStack(4, new ItemStack(Items.EXPERIENCE_BOTTLE, 12));
        }
    }
}
