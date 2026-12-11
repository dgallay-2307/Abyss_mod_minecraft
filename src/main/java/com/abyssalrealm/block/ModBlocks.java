package com.abyssalrealm.block;

import com.abyssalrealm.AbyssalRealm;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.block.PillarBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {
    // Biome 1: Luminescent Forest
    public static final Block MIDNIGHT_GRASS_BLOCK = registerBlock("midnight_grass_block",
            new MidnightGrassBlock(FabricBlockSettings.copyOf(Blocks.GRASS_BLOCK).mapColor(MapColor.BLUE).sounds(BlockSoundGroup.GRASS).strength(0.8F)));

    public static final Block SHADOW_WOOD_LOG = registerBlock("shadow_wood_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_LOG).mapColor(MapColor.DARK_DULL_PINK).sounds(BlockSoundGroup.WOOD).strength(2.5F)));

    public static final Block SHADOW_WOOD_PLANKS = registerBlock("shadow_wood_planks",
            new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).mapColor(MapColor.DARK_DULL_PINK).sounds(BlockSoundGroup.WOOD).strength(2.0F)));

    public static final Block BIOLUMINESCENT_LEAVES = registerBlock("bioluminescent_leaves",
            new BioluminescentLeavesBlock(FabricBlockSettings.copyOf(Blocks.OAK_LEAVES).mapColor(MapColor.CYAN).luminance(state -> 15).sounds(BlockSoundGroup.GRASS).strength(0.3F).nonOpaque()));

    // Biome 2: Crystal Peaks / Obsidian Peaks
    public static final Block VOID_ROCK = registerBlock("void_rock",
            new Block(FabricBlockSettings.copyOf(Blocks.DEEPSLATE).mapColor(MapColor.BLACK).sounds(BlockSoundGroup.DEEPSLATE).strength(4.5F, 9.0F)));

    public static final Block PURPLE_CRYSTAL_PILLAR = registerBlock("purple_crystal_pillar",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.AMETHYST_BLOCK).mapColor(MapColor.PURPLE).sounds(BlockSoundGroup.AMETHYST_BLOCK).luminance(state -> 10).strength(3.0F).nonOpaque()));

    public static final Block PURPLE_CRYSTAL_BLOCK = registerBlock("purple_crystal_block",
            new Block(FabricBlockSettings.copyOf(Blocks.AMETHYST_BLOCK).mapColor(MapColor.PURPLE).sounds(BlockSoundGroup.AMETHYST_CLUSTER).luminance(state -> 12).strength(3.0F).nonOpaque()));

    public static final Block AETHERIUM_ORE = registerBlock("aetherium_ore",
            new Block(FabricBlockSettings.create().mapColor(MapColor.DEEPSLATE_GRAY).requiresTool().strength(50.0F, 1200.0F).sounds(BlockSoundGroup.NETHERITE).luminance(state -> 6)));

    // Biome 3: Corrupted Lands
    public static final Block CHARRED_STONE = registerBlock("charred_stone",
            new Block(FabricBlockSettings.copyOf(Blocks.BASALT).mapColor(MapColor.BLACK).sounds(BlockSoundGroup.BASALT).strength(3.0F, 6.0F)));

    public static final Block PURPLE_MAGMA_BLOCK = registerBlock("purple_magma_block",
            new PurpleMagmaBlock(FabricBlockSettings.copyOf(Blocks.MAGMA_BLOCK).mapColor(MapColor.PURPLE).sounds(BlockSoundGroup.STONE).luminance(state -> 7).strength(1.5F)));

    public static final Block PETRIFIED_WOOD_LOG = registerBlock("petrified_wood_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.BASALT).mapColor(MapColor.STONE_GRAY).sounds(BlockSoundGroup.STONE).strength(3.5F)));

    // Dungeon & Boss Blocks
    public static final Block CITADEL_STONE = registerBlock("citadel_stone",
            new Block(FabricBlockSettings.copyOf(Blocks.DEEPSLATE_BRICKS).mapColor(MapColor.DEEPSLATE_GRAY).sounds(BlockSoundGroup.DEEPSLATE_BRICKS).strength(60.0F, 3600000.0F)));

    public static final Block ASTRAL_CRYSTAL_BLOCK = registerBlock("astral_crystal_block",
            new Block(FabricBlockSettings.copyOf(Blocks.AMETHYST_BLOCK).mapColor(MapColor.PURPLE).sounds(BlockSoundGroup.AMETHYST_BLOCK).luminance(state -> 14).strength(2.0F).nonOpaque()));

    public static final Block ABYSSAL_CORE_BLOCK = registerBlock("abyssal_core_block",
            new AbyssalCoreBlock(FabricBlockSettings.create().mapColor(MapColor.PURPLE).strength(55.0F, 3600000.0F).luminance(state -> 15).sounds(BlockSoundGroup.AMETHYST_BLOCK).nonOpaque()));

    public static final Block LUMINOUS_JELLY_BLOCK = registerBlock("luminous_jelly_block",
            new LuminousJellyBlock(FabricBlockSettings.copyOf(Blocks.SLIME_BLOCK).mapColor(MapColor.CYAN).luminance(state -> 12).sounds(BlockSoundGroup.SLIME).strength(0.4F).nonOpaque()));

    public static final Block ABYSSAL_PORTAL = registerBlockWithoutItem("abyssal_portal",
            new AbyssalPortalBlock(FabricBlockSettings.copyOf(Blocks.NETHER_PORTAL).noCollision().luminance(state -> 11).strength(-1.0F, 3600000.0F).nonOpaque()));

    // Biome Harmony & Decorative Blocks
    public static final Block LUMINOUS_MOSS_BLOCK = registerBlock("luminous_moss_block",
            new Block(FabricBlockSettings.copyOf(Blocks.MOSS_BLOCK).mapColor(MapColor.TEAL).sounds(BlockSoundGroup.MOSS_BLOCK).luminance(state -> 4).strength(0.5F)));

    public static final Block VOID_COBBLESTONE = registerBlock("void_cobblestone",
            new Block(FabricBlockSettings.copyOf(Blocks.COBBLED_DEEPSLATE).mapColor(MapColor.BLACK).sounds(BlockSoundGroup.DEEPSLATE).strength(4.0F, 8.0F)));

    public static final Block SCORCHED_ASH_BLOCK = registerBlock("scorched_ash_block",
            new Block(FabricBlockSettings.copyOf(Blocks.SOUL_SOIL).mapColor(MapColor.GRAY).sounds(BlockSoundGroup.SOUL_SOIL).strength(0.8F)));

    public static final Block ABYSSAL_FERN = registerBlock("abyssal_fern",
            new Block(FabricBlockSettings.copyOf(Blocks.FERN).mapColor(MapColor.CYAN).noCollision().breakInstantly().nonOpaque().luminance(state -> 6).sounds(BlockSoundGroup.GRASS)));

    public static final Block HANGING_SPORE_VINES = registerBlock("hanging_spore_vines",
            new Block(FabricBlockSettings.copyOf(Blocks.CAVE_VINES).mapColor(MapColor.CYAN).noCollision().breakInstantly().nonOpaque().luminance(state -> 10).sounds(BlockSoundGroup.CAVE_VINES)));

    public static final Block CORRUPTED_ROOTS = registerBlock("corrupted_roots",
            new Block(FabricBlockSettings.copyOf(Blocks.CRIMSON_ROOTS).mapColor(MapColor.DARK_RED).noCollision().breakInstantly().nonOpaque().luminance(state -> 5).sounds(BlockSoundGroup.ROOTS)));

    public static final Block GLOWING_ABYSS_MUSHROOM = registerBlock("glowing_abyss_mushroom",
            new Block(FabricBlockSettings.copyOf(Blocks.BROWN_MUSHROOM).mapColor(MapColor.CYAN).noCollision().breakInstantly().nonOpaque().luminance(state -> 11).sounds(BlockSoundGroup.FUNGUS)));

    public static final Block AMETHYST_CRYSTAL_CLUSTER = registerBlock("amethyst_crystal_cluster",
            new Block(FabricBlockSettings.copyOf(Blocks.AMETHYST_CLUSTER).mapColor(MapColor.PURPLE).noCollision().nonOpaque().luminance(state -> 9).strength(1.5F).sounds(BlockSoundGroup.AMETHYST_CLUSTER)));

    // Gothic Abyssal Manor Building & Furniture Blocks
    public static final Block CARVED_CITADEL_PILLAR = registerBlock("carved_citadel_pillar",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.DEEPSLATE_BRICKS).mapColor(MapColor.DEEPSLATE_GRAY).sounds(BlockSoundGroup.DEEPSLATE_BRICKS).strength(25.0F, 1200.0F)));

    public static final Block ABYSSAL_STAINED_GLASS = registerBlock("abyssal_stained_glass",
            new net.minecraft.block.GlassBlock(FabricBlockSettings.copyOf(Blocks.PURPLE_STAINED_GLASS).mapColor(MapColor.PURPLE).nonOpaque().luminance(state -> 4).sounds(BlockSoundGroup.GLASS).strength(1.0F)));

    public static final Block SHADOW_WOOD_BOOKSHELF = registerBlock("shadow_wood_bookshelf",
            new Block(FabricBlockSettings.copyOf(Blocks.BOOKSHELF).mapColor(MapColor.DARK_DULL_PINK).sounds(BlockSoundGroup.WOOD).strength(2.0F)));

    public static final Block ABYSSAL_CARPET = registerBlock("abyssal_carpet",
            new net.minecraft.block.CarpetBlock(FabricBlockSettings.copyOf(Blocks.PURPLE_CARPET).mapColor(MapColor.PURPLE).noCollision().nonOpaque().sounds(BlockSoundGroup.WOOL).strength(0.2F)));

    public static final Block VOID_CHANDELIER = registerBlock("void_chandelier",
            new Block(FabricBlockSettings.copyOf(Blocks.LANTERN).mapColor(MapColor.CYAN).noCollision().nonOpaque().luminance(state -> 15).sounds(BlockSoundGroup.LANTERN).strength(2.0F)));

    public static final Block ABYSSAL_BRAZIER = registerBlock("abyssal_brazier",
            new AbyssalBrazierBlock(FabricBlockSettings.copyOf(Blocks.SOUL_CAMPFIRE).mapColor(MapColor.PURPLE).nonOpaque().luminance(state -> 15).sounds(BlockSoundGroup.METAL).strength(3.0F)));

    public static final Block SHADOW_WOOD_TABLE = registerBlock("shadow_wood_table",
            new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).mapColor(MapColor.DARK_DULL_PINK).nonOpaque().sounds(BlockSoundGroup.WOOD).strength(2.0F)));

    public static final Block SHADOW_WOOD_CHAIR = registerBlock("shadow_wood_chair",
            new SittableDecorBlock(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).mapColor(MapColor.DARK_DULL_PINK).nonOpaque().sounds(BlockSoundGroup.WOOD).strength(2.0F),
                    Block.createCuboidShape(2.5, 0.0, 2.5, 13.5, 16.0, 13.5), 0.34, 0.05));

    public static final Block ABYSSAL_THRONE = registerBlock("abyssal_throne",
            new SittableDecorBlock(FabricBlockSettings.copyOf(Blocks.DEEPSLATE_BRICKS).mapColor(MapColor.PURPLE).nonOpaque().luminance(state -> 7).sounds(BlockSoundGroup.DEEPSLATE_BRICKS).strength(20.0F, 1200.0F),
                    Block.createCuboidShape(1.0, 0.0, 1.0, 15.0, 16.0, 15.0), 0.42, 0.06));

    public static final Block VOID_BANNER_BLOCK = registerBlock("void_banner_block",
            new HorizontalDecorBlock(FabricBlockSettings.copyOf(Blocks.PURPLE_WOOL).mapColor(MapColor.PURPLE).noCollision().nonOpaque().luminance(state -> 4).sounds(BlockSoundGroup.WOOL).strength(1.0F),
                    Block.createCuboidShape(1.0, 0.0, 1.0, 15.0, 16.0, 15.0)));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(AbyssalRealm.MOD_ID, name), block);
    }

    private static Block registerBlockWithoutItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, new Identifier(AbyssalRealm.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, new Identifier(AbyssalRealm.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static void registerModBlocks() {
        AbyssalRealm.LOGGER.info("Registering Mod Blocks for " + AbyssalRealm.MOD_ID);
    }
}
