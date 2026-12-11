package com.abyssalrealm;

import com.abyssalrealm.block.ModBlocks;
import com.abyssalrealm.entity.ModEntities;
import com.abyssalrealm.item.ModItemGroups;
import com.abyssalrealm.item.ModItems;
import com.abyssalrealm.world.AbyssalCommands;
import com.abyssalrealm.world.AbyssalEcosystemSpawner;
import com.abyssalrealm.world.biome.ModBiomes;
import com.abyssalrealm.world.feature.ModFeatures;
import com.abyssalrealm.world.structure.DungeonSpawner;
import net.fabricmc.api.ModInitializer;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AbyssalRealm implements ModInitializer {
    public static final String MOD_ID = "abyssalrealm";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final RegistryKey<World> ABYSSAL_REALM_WORLD_KEY = RegistryKey.of(
            RegistryKeys.WORLD,
            new Identifier(MOD_ID, "abyssal_realm")
    );

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Abyssal Realm Mod...");

        ModBlocks.registerModBlocks();
        ModItems.registerModItems();
        ModItemGroups.registerItemGroups();
        ModEntities.registerModEntities();
        ModBiomes.registerBiomes();
        ModFeatures.registerModFeatures();
        DungeonSpawner.register();
        AbyssalEcosystemSpawner.register();
        AbyssalCommands.registerCommands();

        LOGGER.info("Abyssal Realm Mod successfully initialized!");
    }
}
