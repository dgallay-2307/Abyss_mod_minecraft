package com.abyssalrealm.world.feature;

import com.abyssalrealm.AbyssalRealm;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;

public class ModFeatures {
    public static final Feature<DefaultFeatureConfig> UPSIDE_DOWN_SHADOW_TREE = Registry.register(
            Registries.FEATURE,
            new Identifier(AbyssalRealm.MOD_ID, "upside_down_shadow_tree"),
            new UpsideDownShadowTreeFeature(DefaultFeatureConfig.CODEC)
    );

    public static void registerModFeatures() {
        AbyssalRealm.LOGGER.info("Registering Mod Features for " + AbyssalRealm.MOD_ID);
    }
}
