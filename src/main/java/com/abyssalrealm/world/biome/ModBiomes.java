package com.abyssalrealm.world.biome;

import com.abyssalrealm.AbyssalRealm;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;

public class ModBiomes {
    public static final RegistryKey<Biome> LUMINESCENT_FOREST = RegistryKey.of(
            RegistryKeys.BIOME,
            new Identifier(AbyssalRealm.MOD_ID, "luminescent_forest")
    );

    public static final RegistryKey<Biome> CRYSTAL_PEAKS = RegistryKey.of(
            RegistryKeys.BIOME,
            new Identifier(AbyssalRealm.MOD_ID, "crystal_peaks")
    );

    public static final RegistryKey<Biome> CORRUPTED_LANDS = RegistryKey.of(
            RegistryKeys.BIOME,
            new Identifier(AbyssalRealm.MOD_ID, "corrupted_lands")
    );

    public static void registerBiomes() {
        AbyssalRealm.LOGGER.info("Registering Mod Biomes for " + AbyssalRealm.MOD_ID);
    }
}
