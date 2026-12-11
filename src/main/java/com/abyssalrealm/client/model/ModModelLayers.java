package com.abyssalrealm.client.model;

import com.abyssalrealm.AbyssalRealm;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModModelLayers {
    // Original Mobs & Bosses
    public static final EntityModelLayer SHADOW_STALKER = layer("shadow_stalker");
    public static final EntityModelLayer CRYSTAL_SENTINEL = layer("crystal_sentinel");
    public static final EntityModelLayer ROCK_COLOSSUS = layer("rock_colossus");
    public static final EntityModelLayer VOID_ARCHON = layer("void_archon");
    public static final EntityModelLayer FORGED_TITAN = layer("forged_titan");

    // 13 New Biome Fauna & Predators
    public static final EntityModelLayer SPORE_JELLY = layer("spore_jelly");
    public static final EntityModelLayer MIDNIGHT_STAG = layer("midnight_stag");
    public static final EntityModelLayer ABYSSAL_FIREFLY = layer("abyssal_firefly");
    public static final EntityModelLayer CANOPY_WEAVER = layer("canopy_weaver");
    public static final EntityModelLayer SPORE_LURKER = layer("spore_lurker");
    public static final EntityModelLayer CRYSTAL_BEETLE = layer("crystal_beetle");
    public static final EntityModelLayer VOID_MANTA = layer("void_manta");
    public static final EntityModelLayer PRISM_WISP = layer("prism_wisp");
    public static final EntityModelLayer OBSIDIAN_HOUND = layer("obsidian_hound");
    public static final EntityModelLayer ASH_STRIDER = layer("ash_strider");
    public static final EntityModelLayer EMBER_CROW = layer("ember_crow");
    public static final EntityModelLayer MAGMA_CRAWLER = layer("magma_crawler");
    public static final EntityModelLayer CINDER_WRAITH = layer("cinder_wraith");

    // 3D Attack Models
    public static final EntityModelLayer CRYSTAL_SHARD = layer("crystal_shard");
    public static final EntityModelLayer MAGMA_GLOB = layer("magma_glob");
    public static final EntityModelLayer CRYSTAL_SPIKE = layer("crystal_spike");
    public static final EntityModelLayer TITAN_LASER_BEAM = layer("titan_laser_beam");
    public static final EntityModelLayer VOID_SHOCKWAVE = layer("void_shockwave");
    public static final EntityModelLayer VOID_LIGHTNING = layer("void_lightning");
    public static final EntityModelLayer VOID_SINGULARITY = layer("void_singularity");

    private static EntityModelLayer layer(String name) {
        return new EntityModelLayer(new Identifier(AbyssalRealm.MOD_ID, name), "main");
    }
}
