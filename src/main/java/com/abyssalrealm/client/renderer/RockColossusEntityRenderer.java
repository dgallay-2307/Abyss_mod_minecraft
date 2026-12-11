package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.client.model.RockColossusModel;
import com.abyssalrealm.entity.RockColossusEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

public class RockColossusEntityRenderer extends MobEntityRenderer<RockColossusEntity, RockColossusModel> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/rock_colossus.png");

    public RockColossusEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new RockColossusModel(context.getPart(ModModelLayers.ROCK_COLOSSUS)), 0.8F);
    }

    @Override
    public Identifier getTexture(RockColossusEntity entity) {
        return TEXTURE;
    }
}
