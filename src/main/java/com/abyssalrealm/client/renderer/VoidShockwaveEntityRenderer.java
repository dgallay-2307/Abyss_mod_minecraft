package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.client.model.VoidShockwaveModel;
import com.abyssalrealm.entity.attack.VoidShockwaveEntity;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class VoidShockwaveEntityRenderer extends EntityRenderer<VoidShockwaveEntity> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/attack/void_shockwave.png");
    private final VoidShockwaveModel<VoidShockwaveEntity> model;

    public VoidShockwaveEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new VoidShockwaveModel<>(context.getPart(ModModelLayers.VOID_SHOCKWAVE));
    }

    @Override
    public void render(VoidShockwaveEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        float progress = Math.min(1.0F, (entity.age + tickDelta) / (float) VoidShockwaveEntity.MAX_AGE);
        float radiusScale = 0.8F + progress * 7.2F;
        float heightScale = 1.6F * (1.0F - progress * 0.45F);
        float alpha = Math.max(0.05F, 1.0F - progress * 0.9F);

        matrices.push();
        matrices.scale(-radiusScale, -heightScale, radiusScale);
        matrices.translate(0.0F, -1.501F, 0.0F);

        this.model.setAngles(entity, 0.0F, 0.0F, entity.age + tickDelta, 0.0F, 0.0F);
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(TEXTURE));
        this.model.render(matrices, consumer, LightmapTextureManager.MAX_LIGHT_COORDINATE, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, alpha);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(VoidShockwaveEntity entity) {
        return TEXTURE;
    }
}
