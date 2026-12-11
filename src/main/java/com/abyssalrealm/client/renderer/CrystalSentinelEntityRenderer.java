package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.CrystalSentinelModel;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.entity.CrystalSentinelEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public class CrystalSentinelEntityRenderer extends MobEntityRenderer<CrystalSentinelEntity, CrystalSentinelModel> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/crystal_sentinel.png");

    public CrystalSentinelEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new CrystalSentinelModel(context.getPart(ModModelLayers.CRYSTAL_SENTINEL)), 0.5F);
    }

    @Nullable
    @Override
    protected RenderLayer getRenderLayer(CrystalSentinelEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        if (showBody) {
            return RenderLayer.getEntityTranslucent(this.getTexture(entity));
        }
        return super.getRenderLayer(entity, showBody, translucent, showOutline);
    }

    @Override
    public Identifier getTexture(CrystalSentinelEntity entity) {
        return TEXTURE;
    }
}
