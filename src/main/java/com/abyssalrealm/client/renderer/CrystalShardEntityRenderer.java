package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.CrystalShardModel;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.entity.CrystalShardEntity;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class CrystalShardEntityRenderer extends EntityRenderer<CrystalShardEntity> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/attack/crystal_shard_projectile.png");
    private final CrystalShardModel<CrystalShardEntity> model;

    public CrystalShardEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new CrystalShardModel<>(context.getPart(ModModelLayers.CRYSTAL_SHARD));
    }

    @Override
    public void render(CrystalShardEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        matrices.push();
        float lerpedYaw = MathHelper.lerp(tickDelta, entity.prevYaw, entity.getYaw());
        float lerpedPitch = MathHelper.lerp(tickDelta, entity.prevPitch, entity.getPitch());
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(lerpedYaw - 180.0F));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(lerpedPitch));
        matrices.scale(-1.0F, -1.0F, 1.0F);
        matrices.translate(0.0F, -1.25F, 0.0F);

        this.model.setAngles(entity, 0.0F, 0.0F, entity.age + tickDelta, 0.0F, 0.0F);
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(TEXTURE));
        this.model.render(matrices, consumer, LightmapTextureManager.MAX_LIGHT_COORDINATE, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, 0.95F);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(CrystalShardEntity entity) {
        return TEXTURE;
    }
}
