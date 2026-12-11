package com.abyssalrealm.client;

import com.abyssalrealm.block.ModBlocks;
import com.abyssalrealm.client.model.*;
import com.abyssalrealm.client.renderer.*;
import com.abyssalrealm.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EmptyEntityRenderer;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;

public class AbyssalRealmClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Original Mobs & Bosses Model Layers
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.SHADOW_STALKER, ShadowStalkerModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.CRYSTAL_SENTINEL, CrystalSentinelModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.ROCK_COLOSSUS, RockColossusModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.VOID_ARCHON, VoidArchonModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.FORGED_TITAN, ForgedTitanModel::getTexturedModelData);

        // 13 New Biome Fauna & Predator Model Layers
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.SPORE_JELLY, SporeJellyModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.MIDNIGHT_STAG, MidnightStagModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.ABYSSAL_FIREFLY, AbyssalFireflyModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.CANOPY_WEAVER, CanopyWeaverModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.SPORE_LURKER, SporeLurkerModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.CRYSTAL_BEETLE, CrystalBeetleModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.VOID_MANTA, VoidMantaModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.PRISM_WISP, PrismWispModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.OBSIDIAN_HOUND, ObsidianHoundModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.ASH_STRIDER, AshStriderModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.EMBER_CROW, EmberCrowModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.MAGMA_CRAWLER, MagmaCrawlerModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.CINDER_WRAITH, CinderWraithModel::getTexturedModelData);

        // 3D Attack Model Layers
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.CRYSTAL_SHARD, CrystalShardModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.MAGMA_GLOB, MagmaGlobModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.CRYSTAL_SPIKE, CrystalSpikeModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.TITAN_LASER_BEAM, TitanLaserBeamModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.VOID_SHOCKWAVE, VoidShockwaveModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.VOID_LIGHTNING, VoidLightningModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.VOID_SINGULARITY, VoidSingularityModel::getTexturedModelData);

        // Original Mob & Boss Renderers
        EntityRendererRegistry.register(ModEntities.SHADOW_STALKER, ShadowStalkerEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.CRYSTAL_SENTINEL, CrystalSentinelEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.ROCK_COLOSSUS, RockColossusEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.VOID_ARCHON, VoidArchonBossEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.FORGED_TITAN, ForgedTitanBossEntityRenderer::new);

        // 13 New Biome Mob Renderers
        EntityRendererRegistry.register(ModEntities.SPORE_JELLY, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.SPORE_JELLY, SporeJellyModel::new, "spore_jelly", 0.35F, true, 1.0F));
        EntityRendererRegistry.register(ModEntities.MIDNIGHT_STAG, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.MIDNIGHT_STAG, MidnightStagModel::new, "midnight_stag", 0.65F, false, 1.05F));
        EntityRendererRegistry.register(ModEntities.ABYSSAL_FIREFLY, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.ABYSSAL_FIREFLY, AbyssalFireflyModel::new, "abyssal_firefly", 0.2F, true, 0.85F));
        EntityRendererRegistry.register(ModEntities.CANOPY_WEAVER, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.CANOPY_WEAVER, CanopyWeaverModel::new, "canopy_weaver", 0.7F, false, 1.0F));
        EntityRendererRegistry.register(ModEntities.SPORE_LURKER, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.SPORE_LURKER, SporeLurkerModel::new, "spore_lurker", 0.55F, false, 1.0F));
        EntityRendererRegistry.register(ModEntities.CRYSTAL_BEETLE, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.CRYSTAL_BEETLE, CrystalBeetleModel::new, "crystal_beetle", 0.5F, false, 1.0F));
        EntityRendererRegistry.register(ModEntities.VOID_MANTA, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.VOID_MANTA, VoidMantaModel::new, "void_manta", 1.1F, true, 1.25F));
        EntityRendererRegistry.register(ModEntities.PRISM_WISP, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.PRISM_WISP, PrismWispModel::new, "prism_wisp", 0.35F, true, 1.0F));
        EntityRendererRegistry.register(ModEntities.OBSIDIAN_HOUND, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.OBSIDIAN_HOUND, ObsidianHoundModel::new, "obsidian_hound", 0.55F, false, 1.05F));
        EntityRendererRegistry.register(ModEntities.ASH_STRIDER, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.ASH_STRIDER, AshStriderModel::new, "ash_strider", 0.7F, false, 1.05F));
        EntityRendererRegistry.register(ModEntities.EMBER_CROW, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.EMBER_CROW, EmberCrowModel::new, "ember_crow", 0.3F, false, 1.0F));
        EntityRendererRegistry.register(ModEntities.MAGMA_CRAWLER, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.MAGMA_CRAWLER, MagmaCrawlerModel::new, "magma_crawler", 0.6F, false, 1.05F));
        EntityRendererRegistry.register(ModEntities.CINDER_WRAITH, ctx -> new SimpleAbyssalMobRenderer<>(ctx, ModModelLayers.CINDER_WRAITH, CinderWraithModel::new, "cinder_wraith", 0.45F, true, 1.0F));

        // Custom 3D Attack Renderers
        EntityRendererRegistry.register(ModEntities.CRYSTAL_SHARD, CrystalShardEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.MAGMA_GLOB, MagmaGlobEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.CRYSTAL_SPIKE, CrystalSpikeEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.TITAN_LASER_BEAM, TitanLaserBeamEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.VOID_SHOCKWAVE, VoidShockwaveEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.VOID_LIGHTNING, VoidLightningEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.VOID_SINGULARITY, VoidSingularityEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.THRONE_SEAT, EmptyEntityRenderer::new);

        // Player Throwable & Arrow Projectiles
        EntityRendererRegistry.register(ModEntities.SPORE_BOMB, FlyingItemEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.LIGHT_FLASK, FlyingItemEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.SHADOW_PEARL, FlyingItemEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.SPORE_ARROW, AbyssalArrowEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.EMBER_ARROW, AbyssalArrowEntityRenderer::new);

        // Block Render Layers
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BIOLUMINESCENT_LEAVES, RenderLayer.getCutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ABYSSAL_CORE_BLOCK, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ABYSSAL_FERN, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.HANGING_SPORE_VINES, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CORRUPTED_ROOTS, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.GLOWING_ABYSS_MUSHROOM, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.AMETHYST_CRYSTAL_CLUSTER, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ABYSSAL_CARPET, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.VOID_CHANDELIER, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ABYSSAL_BRAZIER, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.SHADOW_WOOD_TABLE, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.SHADOW_WOOD_CHAIR, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ABYSSAL_THRONE, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.VOID_BANNER_BLOCK, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ABYSSAL_STAINED_GLASS, RenderLayer.getTranslucent());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PURPLE_CRYSTAL_BLOCK, RenderLayer.getTranslucent());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PURPLE_CRYSTAL_PILLAR, RenderLayer.getTranslucent());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ABYSSAL_PORTAL, RenderLayer.getTranslucent());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ASTRAL_CRYSTAL_BLOCK, RenderLayer.getTranslucent());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.LUMINOUS_JELLY_BLOCK, RenderLayer.getTranslucent());
    }
}
