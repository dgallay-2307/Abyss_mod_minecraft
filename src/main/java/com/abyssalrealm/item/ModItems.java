package com.abyssalrealm.item;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.entity.attack.MagmaGlobEntity;
import com.abyssalrealm.entity.projectile.LightFlaskEntity;
import com.abyssalrealm.entity.projectile.ShadowPearlEntity;
import com.abyssalrealm.entity.projectile.SporeBombEntity;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.List;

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

    // Boss Drops, Weapons & Forged Titan Armor
    public static final Item TITAN_FORGEHAMMER = registerItem("titan_forgehammer",
            new TitanForgehammerItem(new FabricItemSettings().fireproof().rarity(Rarity.EPIC).maxCount(1)));
    public static final Item TITAN_LASER_CORE = registerItem("titan_laser_core",
            new TitanLaserCoreItem(new FabricItemSettings().fireproof().rarity(Rarity.EPIC).maxDamage(400)));
    public static final Item TITAN_FORGED_PLATING = registerItem("titan_forged_plating",
            new Item(new FabricItemSettings().fireproof().rarity(Rarity.RARE)));
    public static final Item TITAN_HELMET = registerItem("titan_helmet",
            new TitanArmorItem(ArmorItem.Type.HELMET, new FabricItemSettings().fireproof().rarity(Rarity.EPIC)));
    public static final Item TITAN_CHESTPLATE = registerItem("titan_chestplate",
            new TitanArmorItem(ArmorItem.Type.CHESTPLATE, new FabricItemSettings().fireproof().rarity(Rarity.EPIC)));
    public static final Item TITAN_LEGGINGS = registerItem("titan_leggings",
            new TitanArmorItem(ArmorItem.Type.LEGGINGS, new FabricItemSettings().fireproof().rarity(Rarity.EPIC)));
    public static final Item TITAN_BOOTS = registerItem("titan_boots",
            new TitanArmorItem(ArmorItem.Type.BOOTS, new FabricItemSettings().fireproof().rarity(Rarity.EPIC)));
    public static final Item ARCHON_CROWN = registerItem("archon_crown",
            new ArchonCrownItem(new FabricItemSettings().fireproof().rarity(Rarity.EPIC)));
    public static final Item ECLIPSE_ESSENCE = registerItem("eclipse_essence",
            new Item(new FabricItemSettings().fireproof().rarity(Rarity.RARE)));

    // 18 Raw Mob Drops & Abyssal Food
    public static final Item MIDNIGHT_VENISON = registerItem("midnight_venison",
            new Item(new FabricItemSettings().food(new FoodComponent.Builder().hunger(3).saturationModifier(0.3F).meat().build())));
    public static final Item COOKED_MIDNIGHT_VENISON = registerItem("cooked_midnight_venison",
            new Item(new FabricItemSettings().food(new FoodComponent.Builder()
                    .hunger(9).saturationModifier(0.9F).meat()
                    .statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 900, 0), 1.0F)
                    .build())));
    public static final Item LUMINOUS_ANTLER = registerItem("luminous_antler",
            new Item(new FabricItemSettings()));
    public static final Item BIOLUMINESCENT_JELLY = registerItem("bioluminescent_jelly",
            new Item(new FabricItemSettings().food(new FoodComponent.Builder()
                    .hunger(3).saturationModifier(0.4F).alwaysEdible()
                    .statusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 500, 0), 1.0F)
                    .build())));
    public static final Item FIREFLY_DUST = registerItem("firefly_dust",
            new Item(new FabricItemSettings()));
    public static final Item VOID_SILK = registerItem("void_silk",
            new Item(new FabricItemSettings()));
    public static final Item SPORE_GLAND = registerItem("spore_gland",
            new Item(new FabricItemSettings()));
    public static final Item CRYSTAL_CARAPACE = registerItem("crystal_carapace",
            new Item(new FabricItemSettings()));
    public static final Item VOID_MEMBRANE = registerItem("void_membrane",
            new VoidMembraneItem(new FabricItemSettings()));
    public static final Item CRYSTAL_PRISM = registerItem("crystal_prism",
            new Item(new FabricItemSettings()));
    public static final Item PRISM_SPARK = registerItem("prism_spark",
            new Item(new FabricItemSettings()));
    public static final Item OBSIDIAN_FANG = registerItem("obsidian_fang",
            new Item(new FabricItemSettings()));
    public static final Item FIREPROOF_ASH_LEATHER = registerItem("fireproof_ash_leather",
            new Item(new FabricItemSettings().fireproof()));
    public static final Item EMBER_FEATHER = registerItem("ember_feather",
            new Item(new FabricItemSettings().fireproof()));
    public static final Item PURPLE_MAGMA_GLAND = registerItem("purple_magma_gland",
            new Item(new FabricItemSettings().fireproof()));
    public static final Item CINDER_VEIL = registerItem("cinder_veil",
            new Item(new FabricItemSettings().fireproof()));
    public static final Item SHADOW_ESSENCE = registerItem("shadow_essence",
            new Item(new FabricItemSettings()));
    public static final Item VOID_ROCK_CORE = registerItem("void_rock_core",
            new Item(new FabricItemSettings().fireproof()));

    // 19 Crafted Gear, Weapons, Consumables, Arrows & Boss Summoners
    public static final Item LEVITATION_ELIXIR = registerItem("levitation_elixir",
            new ElixirItem(new FabricItemSettings().maxCount(16),
                    "Confère Saut Boost III + Chute Lente (45s)",
                    List.of(
                            () -> new StatusEffectInstance(StatusEffects.JUMP_BOOST, 900, 2),
                            () -> new StatusEffectInstance(StatusEffects.SLOW_FALLING, 900, 0)
                    )));
    public static final Item NIGHT_VISION_ELIXIR = registerItem("night_vision_elixir",
            new ElixirItem(new FabricItemSettings().maxCount(16),
                    "Confère Vision Nocturne (3 minutes)",
                    List.of(() -> new StatusEffectInstance(StatusEffects.NIGHT_VISION, 3600, 0))));
    public static final Item LIGHT_FLASK = registerItem("light_flask",
            new SimpleThrownItem(new FabricItemSettings().maxCount(16), LightFlaskEntity::new, 1.4F, 12,
                    "Lançable : Pose une source de lumière niv.15 & Vision Nocturne"));
    public static final Item CANOPY_GRAPPLING_HOOK = registerItem("canopy_grappling_hook",
            new CanopyGrapplingHookItem(new FabricItemSettings().maxDamage(320).rarity(Rarity.UNCOMMON)));
    public static final Item SPORE_BOMB = registerItem("spore_bomb",
            new SimpleThrownItem(new FabricItemSettings().maxCount(16), SporeBombEntity::new, 1.35F, 20,
                    "Lançable : Explose en nuage de Poison II + Cécité"));
    public static final Item SPORE_ARROW = registerItem("spore_arrow",
            new SporeArrowItem(new FabricItemSettings()));
    public static final Item CRYSTAL_SHIELD = registerItem("crystal_shield",
            new CrystalShieldItem(new FabricItemSettings().maxDamage(1200).fireproof().rarity(Rarity.RARE)));
    public static final Item VOID_GLIDER_CLOAK = registerItem("void_glider_cloak",
            new VoidGliderCloakItem(new FabricItemSettings().rarity(Rarity.RARE)));
    public static final Item CRYSTAL_STAFF = registerItem("crystal_staff",
            new CrystalStaffItem(new FabricItemSettings().maxDamage(450).rarity(Rarity.RARE)));
    public static final Item ABYSSAL_DUNGEON_COMPASS = registerItem("abyssal_dungeon_compass",
            new AbyssalDungeonCompassItem(new FabricItemSettings().maxCount(1).rarity(Rarity.RARE)));
    public static final Item OBSIDIAN_DAGGERS = registerItem("obsidian_daggers",
            new ObsidianDaggersItem(new FabricItemSettings().maxDamage(1800).fireproof().rarity(Rarity.RARE)));
    public static final Item ASH_BOOTS = registerItem("ash_boots",
            new AshBootsItem(new FabricItemSettings().fireproof().rarity(Rarity.UNCOMMON)));
    public static final Item EMBER_ARROW = registerItem("ember_arrow",
            new EmberArrowItem(new FabricItemSettings().fireproof()));
    public static final Item MAGMA_ORB = registerItem("magma_orb",
            new SimpleThrownItem(new FabricItemSettings().maxCount(16).fireproof(), MagmaGlobEntity::new, 1.45F, 18,
                    "Lançable : Orbe 3D explosif enflammant & appliquant Wither"));
    public static final Item SMOKE_CLOAK = registerItem("smoke_cloak",
            new SmokeCloakItem(new FabricItemSettings().maxDamage(64).rarity(Rarity.UNCOMMON)));
    public static final Item SHADOW_PEARL = registerItem("shadow_pearl",
            new SimpleThrownItem(new FabricItemSettings().maxCount(16), ShadowPearlEntity::new, 1.6F, 20,
                    "Lançable : Téléportation courte sans aucun dégât de chute"));
    public static final Item RESILIENCE_CHARM = registerItem("resilience_charm",
            new ResilienceCharmItem(new FabricItemSettings().maxDamage(32).fireproof().rarity(Rarity.RARE)));
    public static final Item ARCHON_SUMMON_SEAL = registerItem("archon_summon_seal",
            new BossSummonItem(new FabricItemSettings().maxCount(4).fireproof().rarity(Rarity.EPIC), false));
    public static final Item TITAN_SUMMON_CORE = registerItem("titan_summon_core",
            new BossSummonItem(new FabricItemSettings().maxCount(4).fireproof().rarity(Rarity.EPIC), true));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(AbyssalRealm.MOD_ID, name), item);
    }

    public static void registerModItems() {
        AbyssalRealm.LOGGER.info("Registering Mod Items for " + AbyssalRealm.MOD_ID);
        // Ember Feather burns for 12 items (2400 ticks) in furnaces!
        FuelRegistry.INSTANCE.add(EMBER_FEATHER, 2400);
        TitanForgehammerItem.registerHammerEvents();
        CrystalShieldItem.registerShieldEvents();
    }
}
