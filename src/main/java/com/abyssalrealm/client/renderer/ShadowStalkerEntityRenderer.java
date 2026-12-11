package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.client.model.ShadowStalkerModel;
import com.abyssalrealm.entity.ShadowStalkerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public class ShadowStalkerEntityRenderer extends MobEntityRenderer<ShadowStalkerEntity, ShadowStalkerModel> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/shadow_stalker.png");

    public ShadowStalkerEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new ShadowStalkerModel(context.getPart(ModModelLayers.SHADOW_STALKER)), 0.5F);
    }

    @Nullable
    @Override
    protected RenderLayer getRenderLayer(ShadowStalkerEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        if (showBody) {
            return RenderLayer.getEntityTranslucent(this.getTexture(entity));
        }
        return super.getRenderLayer(entity, showBody, translucent, showOutline);
    }

    @Override
    public Identifier getTexture(ShadowStalkerEntity entity) {
        return TEXTURE;
    }
}
