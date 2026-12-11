package com.abyssalrealm.item;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.entity.ModEntities;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    // Materials & Boss Drops
    public static final Item RAW_AETHERIUM = registerItem("raw_aetherium",
            new Item(new FabricItemSettings().fireproof()));

    public static final Item AETHERIUM_INGOT = registerItem("aetherium_ingot",
            new Item(new FabricItemSettings().fireproof().rarity(Rarity.EPIC)));

    public static final Item ECLIPSE_HEART = registerItem("eclipse_heart",
            new EclipseHeartItem(new FabricItemSettings().maxCount(16).fireproof().rarity(Rarity.RARE)));

    public static final Item ABYSSAL_CORE = registerItem("abyssal_core",
            new Item(new FabricItemSettings().fireproof().rarity(Rarity.EPIC)));

    public static final Item VOID_BLADE = registerItem("void_blade",
            new VoidBladeItem(AetheriumToolMaterial.INSTANCE, 7, -2.2F,
                    new FabricItemSettings().fireproof().rarity(Rarity.EPIC).maxCount(1)));

    // Aetherium Tools
    public static final Item AETHERIUM_SWORD = registerItem("aetherium_sword",
            new SwordItem(AetheriumToolMaterial.INSTANCE, 4, -2.4F, new FabricItemSettings().fireproof()));

    public static final Item AETHERIUM_PICKAXE = registerItem("aetherium_pickaxe",
            new PickaxeItem(AetheriumToolMaterial.INSTANCE, 2, -2.8F, new FabricItemSettings().fireproof()));

    public static final Item AETHERIUM_AXE = registerItem("aetherium_axe",
            new AxeItem(AetheriumToolMaterial.INSTANCE, 6.0F, -3.0F, new FabricItemSettings().fireproof()));

    public static final Item AETHERIUM_SHOVEL = registerItem("aetherium_shovel",
            new ShovelItem(AetheriumToolMaterial.INSTANCE, 2.0F, -3.0F, new FabricItemSettings().fireproof()));

    public static final Item AETHERIUM_HOE = registerItem("aetherium_hoe",
            new HoeItem(AetheriumToolMaterial.INSTANCE, -4, 0.0F, new FabricItemSettings().fireproof()));

    // Aetherium Armor
    public static final Item AETHERIUM_HELMET = registerItem("aetherium_helmet",
            new ArmorItem(AetheriumArmorMaterial.INSTANCE, ArmorItem.Type.HELMET, new FabricItemSettings().fireproof()));

    public static final Item AETHERIUM_CHESTPLATE = registerItem("aetherium_chestplate",
            new ArmorItem(AetheriumArmorMaterial.INSTANCE, ArmorItem.Type.CHESTPLATE, new FabricItemSettings().fireproof()));

    public static final Item AETHERIUM_LEGGINGS = registerItem("aetherium_leggings",
            new ArmorItem(AetheriumArmorMaterial.INSTANCE, ArmorItem.Type.LEGGINGS, new FabricItemSettings().fireproof()));

    public static final Item AETHERIUM_BOOTS = registerItem("aetherium_boots",
            new ArmorItem(AetheriumArmorMaterial.INSTANCE, ArmorItem.Type.BOOTS, new FabricItemSettings().fireproof()));

    // Spawn Eggs
    public static final Item SHADOW_STALKER_SPAWN_EGG = registerItem("shadow_stalker_spawn_egg",
            new SpawnEggItem(ModEntities.SHADOW_STALKER, 0x1a1a24, 0x4a4a6e, new FabricItemSettings()));

    public static final Item CRYSTAL_SENTINEL_SPAWN_EGG = registerItem("crystal_sentinel_spawn_egg",
            new SpawnEggItem(ModEntities.CRYSTAL_SENTINEL, 0x471d6b, 0x9b4dca, new FabricItemSettings()));

    public static final Item ROCK_COLOSSUS_SPAWN_EGG = registerItem("rock_colossus_spawn_egg",
            new SpawnEggItem(ModEntities.ROCK_COLOSSUS, 0x31343a, 0x00e1d9, new FabricItemSettings()));

    public static final Item VOID_ARCHON_SPAWN_EGG = registerItem("void_archon_spawn_egg",
            new SpawnEggItem(ModEntities.VOID_ARCHON, 0x110b1e, 0x7b2cbf, new FabricItemSettings()));

    public static final Item FORGED_TITAN_SPAWN_EGG = registerItem("forged_titan_spawn_egg",
            new SpawnEggItem(ModEntities.FORGED_TITAN, 0x241424, 0xe056fd, new FabricItemSettings()));

    // 13 New Biome Fauna & Predator Spawn Eggs
    public static final Item SPORE_JELLY_SPAWN_EGG = registerItem("spore_jelly_spawn_egg",
            new SpawnEggItem(ModEntities.SPORE_JELLY, 0x0d364d, 0x00f0ff, new FabricItemSettings()));
    public static final Item MIDNIGHT_STAG_SPAWN_EGG = registerItem("midnight_stag_spawn_egg",
            new SpawnEggItem(ModEntities.MIDNIGHT_STAG, 0x12244d, 0x7cf8ff, new FabricItemSettings()));
    public static final Item ABYSSAL_FIREFLY_SPAWN_EGG = registerItem("abyssal_firefly_spawn_egg",
            new SpawnEggItem(ModEntities.ABYSSAL_FIREFLY, 0x091426, 0x00ffff, new FabricItemSettings()));
    public static final Item CANOPY_WEAVER_SPAWN_EGG = registerItem("canopy_weaver_spawn_egg",
            new SpawnEggItem(ModEntities.CANOPY_WEAVER, 0x0f1d3d, 0x00d8f5, new FabricItemSettings()));
    public static final Item SPORE_LURKER_SPAWN_EGG = registerItem("spore_lurker_spawn_egg",
            new SpawnEggItem(ModEntities.SPORE_LURKER, 0x0e3c54, 0x80faff, new FabricItemSettings()));
    public static final Item CRYSTAL_BEETLE_SPAWN_EGG = registerItem("crystal_beetle_spawn_egg",
            new SpawnEggItem(ModEntities.CRYSTAL_BEETLE, 0x3e1166, 0xc77dff, new FabricItemSettings()));
    public static final Item VOID_MANTA_SPAWN_EGG = registerItem("void_manta_spawn_egg",
            new SpawnEggItem(ModEntities.VOID_MANTA, 0x120d24, 0x9d4edd, new FabricItemSettings()));
    public static final Item PRISM_WISP_SPAWN_EGG = registerItem("prism_wisp_spawn_egg",
            new SpawnEggItem(ModEntities.PRISM_WISP, 0x7b2cbf, 0x00f0ff, new FabricItemSettings()));
    public static final Item OBSIDIAN_HOUND_SPAWN_EGG = registerItem("obsidian_hound_spawn_egg",
            new SpawnEggItem(ModEntities.OBSIDIAN_HOUND, 0x120e1f, 0xff66e5, new FabricItemSettings()));
    public static final Item ASH_STRIDER_SPAWN_EGG = registerItem("ash_strider_spawn_egg",
            new SpawnEggItem(ModEntities.ASH_STRIDER, 0x36313d, 0xff7b29, new FabricItemSettings()));
    public static final Item EMBER_CROW_SPAWN_EGG = registerItem("ember_crow_spawn_egg",
            new SpawnEggItem(ModEntities.EMBER_CROW, 0x1a151e, 0xff5e1a, new FabricItemSettings()));
    public static final Item MAGMA_CRAWLER_SPAWN_EGG = registerItem("magma_crawler_spawn_egg",
            new SpawnEggItem(ModEntities.MAGMA_CRAWLER, 0x1b1021, 0xff45d8, new FabricItemSettings()));
    public static final Item CINDER_WRAITH_SPAWN_EGG = registerItem("cinder_wraith_spawn_egg",
            new SpawnEggItem(ModEntities.CINDER_WRAITH, 0x1d0b14, 0xff6b29, new FabricItemSettings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(AbyssalRealm.MOD_ID, name), item);
    }

    public static void registerModItems() {
        AbyssalRealm.LOGGER.info("Registering Mod Items for " + AbyssalRealm.MOD_ID);
    }
}
