package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.MagmaGlobModel;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.entity.attack.MagmaGlobEntity;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class MagmaGlobEntityRenderer extends EntityRenderer<MagmaGlobEntity> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/attack/magma_glob.png");
    private final MagmaGlobModel<MagmaGlobEntity> model;

    public MagmaGlobEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new MagmaGlobModel<>(context.getPart(ModModelLayers.MAGMA_GLOB));
    }

    @Override
    public void render(MagmaGlobEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        matrices.push();
        matrices.scale(-1.0F, -1.0F, 1.0F);
        matrices.translate(0.0F, -1.25F, 0.0F);
        this.model.setAngles(entity, 0.0F, 0.0F, entity.age + tickDelta, 0.0F, 0.0F);
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(TEXTURE));
        this.model.render(matrices, consumer, LightmapTextureManager.MAX_LIGHT_COORDINATE, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, 0.95F);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(MagmaGlobEntity entity) {
        return TEXTURE;
    }
}
