package com.abyssalrealm.item;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final RegistryKey<ItemGroup> ABYSSAL_REALM_GROUP = RegistryKey.of(
            RegistryKeys.ITEM_GROUP,
            new Identifier(AbyssalRealm.MOD_ID, "abyssal_realm_group")
    );

    public static void registerItemGroups() {
        Registry.register(Registries.ITEM_GROUP, ABYSSAL_REALM_GROUP,
                FabricItemGroup.builder()
                        .icon(() -> new ItemStack(ModItems.ECLIPSE_HEART))
                        .displayName(Text.translatable("itemgroup.abyssalrealm.abyssal_realm_group"))
                        .entries((displayContext, entries) -> {
                            // Blocks
                            entries.add(ModBlocks.MIDNIGHT_GRASS_BLOCK);
                            entries.add(ModBlocks.SHADOW_WOOD_LOG);
                            entries.add(ModBlocks.SHADOW_WOOD_PLANKS);
                            entries.add(ModBlocks.BIOLUMINESCENT_LEAVES);
                            entries.add(ModBlocks.VOID_ROCK);
                            entries.add(ModBlocks.PURPLE_CRYSTAL_PILLAR);
                            entries.add(ModBlocks.PURPLE_CRYSTAL_BLOCK);
                            entries.add(ModBlocks.AETHERIUM_ORE);
                            entries.add(ModBlocks.CHARRED_STONE);
                            entries.add(ModBlocks.PURPLE_MAGMA_BLOCK);
                            entries.add(ModBlocks.PETRIFIED_WOOD_LOG);
                            entries.add(ModBlocks.CITADEL_STONE);
                            entries.add(ModBlocks.ASTRAL_CRYSTAL_BLOCK);
                            entries.add(ModBlocks.ABYSSAL_CORE_BLOCK);
                            entries.add(ModBlocks.LUMINOUS_MOSS_BLOCK);
                            entries.add(ModBlocks.VOID_COBBLESTONE);
                            entries.add(ModBlocks.SCORCHED_ASH_BLOCK);
                            entries.add(ModBlocks.ABYSSAL_FERN);
                            entries.add(ModBlocks.HANGING_SPORE_VINES);
                            entries.add(ModBlocks.CORRUPTED_ROOTS);
                            entries.add(ModBlocks.GLOWING_ABYSS_MUSHROOM);
                            entries.add(ModBlocks.AMETHYST_CRYSTAL_CLUSTER);
                            entries.add(ModBlocks.CARVED_CITADEL_PILLAR);
                            entries.add(ModBlocks.ABYSSAL_STAINED_GLASS);
                            entries.add(ModBlocks.SHADOW_WOOD_BOOKSHELF);
                            entries.add(ModBlocks.ABYSSAL_CARPET);
                            entries.add(ModBlocks.VOID_CHANDELIER);
                            entries.add(ModBlocks.ABYSSAL_BRAZIER);
                            entries.add(ModBlocks.SHADOW_WOOD_TABLE);
                            entries.add(ModBlocks.SHADOW_WOOD_CHAIR);
                            entries.add(ModBlocks.ABYSSAL_THRONE);
                            entries.add(ModBlocks.VOID_BANNER_BLOCK);

                            // Items & Drops
                            entries.add(ModItems.ECLIPSE_HEART);
                            entries.add(ModItems.RAW_AETHERIUM);
                            entries.add(ModItems.AETHERIUM_INGOT);
                            entries.add(ModItems.ABYSSAL_CORE);
                            entries.add(ModItems.VOID_BLADE);

                            // Tools
                            entries.add(ModItems.AETHERIUM_SWORD);
                            entries.add(ModItems.AETHERIUM_PICKAXE);
                            entries.add(ModItems.AETHERIUM_AXE);
                            entries.add(ModItems.AETHERIUM_SHOVEL);
                            entries.add(ModItems.AETHERIUM_HOE);

                            // Armor
                            entries.add(ModItems.AETHERIUM_HELMET);
                            entries.add(ModItems.AETHERIUM_CHESTPLATE);
                            entries.add(ModItems.AETHERIUM_LEGGINGS);
                            entries.add(ModItems.AETHERIUM_BOOTS);

                            // Spawn Eggs
                            entries.add(ModItems.SHADOW_STALKER_SPAWN_EGG);
                            entries.add(ModItems.CRYSTAL_SENTINEL_SPAWN_EGG);
                            entries.add(ModItems.ROCK_COLOSSUS_SPAWN_EGG);
                            entries.add(ModItems.VOID_ARCHON_SPAWN_EGG);
                            entries.add(ModItems.FORGED_TITAN_SPAWN_EGG);
                            entries.add(ModItems.SPORE_JELLY_SPAWN_EGG);
                            entries.add(ModItems.MIDNIGHT_STAG_SPAWN_EGG);
                            entries.add(ModItems.ABYSSAL_FIREFLY_SPAWN_EGG);
                            entries.add(ModItems.CANOPY_WEAVER_SPAWN_EGG);
                            entries.add(ModItems.SPORE_LURKER_SPAWN_EGG);
                            entries.add(ModItems.CRYSTAL_BEETLE_SPAWN_EGG);
                            entries.add(ModItems.VOID_MANTA_SPAWN_EGG);
                            entries.add(ModItems.PRISM_WISP_SPAWN_EGG);
                            entries.add(ModItems.OBSIDIAN_HOUND_SPAWN_EGG);
                            entries.add(ModItems.ASH_STRIDER_SPAWN_EGG);
                            entries.add(ModItems.EMBER_CROW_SPAWN_EGG);
                            entries.add(ModItems.MAGMA_CRAWLER_SPAWN_EGG);
                            entries.add(ModItems.CINDER_WRAITH_SPAWN_EGG);
                        })
                        .build()
        );
    }
}
