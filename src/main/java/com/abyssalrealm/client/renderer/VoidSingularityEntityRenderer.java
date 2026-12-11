package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.client.model.VoidSingularityModel;
import com.abyssalrealm.entity.attack.VoidSingularityEntity;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class VoidSingularityEntityRenderer extends EntityRenderer<VoidSingularityEntity> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/attack/void_singularity.png");
    private final VoidSingularityModel<VoidSingularityEntity> model;

    public VoidSingularityEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new VoidSingularityModel<>(context.getPart(ModModelLayers.VOID_SINGULARITY));
    }

    @Override
    public void render(VoidSingularityEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        float t = entity.age + tickDelta;
        float maxAge = (float) VoidSingularityEntity.MAX_AGE;
        float scale;
        if (t < 6.0F) {
            scale = (t / 6.0F) * 1.9F;
        } else if (t > maxAge - 7.0F) {
            scale = Math.max(0.05F, ((maxAge - t) / 7.0F) * 1.9F);
        } else {
            scale = 1.9F + (float) Math.sin(t * 0.45F) * 0.14F;
        }

        matrices.push();
        matrices.scale(-scale, -scale, scale);
        matrices.translate(0.0F, -0.75F, 0.0F);

        this.model.setAngles(entity, 0.0F, 0.0F, t, 0.0F, 0.0F);
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(TEXTURE));
        this.model.render(matrices, consumer, LightmapTextureManager.MAX_LIGHT_COORDINATE, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, 0.95F);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(VoidSingularityEntity entity) {
        return TEXTURE;
    }
}
