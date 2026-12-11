package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.CrystalSpikeModel;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.entity.attack.CrystalSpikeEntity;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public class CrystalSpikeEntityRenderer extends EntityRenderer<CrystalSpikeEntity> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/attack/crystal_spike.png");
    private final CrystalSpikeModel<CrystalSpikeEntity> model;

    public CrystalSpikeEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new CrystalSpikeModel<>(context.getPart(ModModelLayers.CRYSTAL_SPIKE));
    }

    @Override
    public void render(CrystalSpikeEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        float progress = entity.getEruptionProgress(tickDelta);
        if (progress <= 0.01F) {
            return;
        }
        matrices.push();
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-entity.getYaw()));
        // Erupt cleanly upward from ground
        matrices.translate(0.0F, (progress - 1.0F) * 1.4F, 0.0F);
        matrices.scale(-1.25F, -1.25F * (0.35F + 0.65F * progress), 1.25F);
        matrices.translate(0.0F, -1.501F, 0.0F);

        this.model.setAngles(entity, 0.0F, 0.0F, entity.age + tickDelta, 0.0F, 0.0F);
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(TEXTURE));
        this.model.render(matrices, consumer, LightmapTextureManager.MAX_LIGHT_COORDINATE, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, Math.min(1.0F, progress * 1.2F));
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(CrystalSpikeEntity entity) {
        return TEXTURE;
    }
}
