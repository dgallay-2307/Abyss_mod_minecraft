package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.client.model.VoidLightningModel;
import com.abyssalrealm.entity.attack.VoidLightningEntity;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class VoidLightningEntityRenderer extends EntityRenderer<VoidLightningEntity> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/attack/void_lightning.png");
    private final VoidLightningModel<VoidLightningEntity> model;

    public VoidLightningEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new VoidLightningModel<>(context.getPart(ModModelLayers.VOID_LIGHTNING));
    }

    @Override
    public void render(VoidLightningEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        float progress = Math.min(1.0F, (entity.age + tickDelta) / (float) VoidLightningEntity.MAX_AGE);
        float width = 1.4F * (1.0F - progress * 0.65F);
        float alpha = Math.max(0.08F, 1.0F - progress * 0.85F);

        matrices.push();
        // Tall vertical purple lightning column reaching ~14 blocks skyward
        matrices.scale(-width, -4.5F, width);
        matrices.translate(0.0F, -1.501F, 0.0F);

        this.model.setAngles(entity, 0.0F, 0.0F, entity.age + tickDelta, 0.0F, 0.0F);
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(TEXTURE));
        this.model.render(matrices, consumer, LightmapTextureManager.MAX_LIGHT_COORDINATE, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, alpha);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(VoidLightningEntity entity) {
        return TEXTURE;
    }
}
