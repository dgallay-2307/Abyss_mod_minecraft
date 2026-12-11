package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.client.model.TitanLaserBeamModel;
import com.abyssalrealm.entity.attack.TitanLaserBeamEntity;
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
import net.minecraft.util.math.Vec3d;

public class TitanLaserBeamEntityRenderer extends EntityRenderer<TitanLaserBeamEntity> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/attack/titan_laser_beam.png");
    private final TitanLaserBeamModel<TitanLaserBeamEntity> model;

    public TitanLaserBeamEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new TitanLaserBeamModel<>(context.getPart(ModModelLayers.TITAN_LASER_BEAM));
    }

    @Override
    public void render(TitanLaserBeamEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        Vec3d start = entity.getPos();
        Vec3d end = entity.getTargetPos();
        Vec3d diff = end.subtract(start);
        double dist = diff.length();
        if (dist < 0.05) return;

        float lifeProgress = (entity.age + tickDelta) / (float) TitanLaserBeamEntity.MAX_AGE;
        float thickness = lifeProgress < 0.65F ? 1.15F : Math.max(0.05F, 1.15F * (1.0F - (lifeProgress - 0.65F) / 0.35F));
        float alpha = Math.max(0.1F, 1.0F - lifeProgress * 0.75F);

        double horiz = Math.sqrt(diff.x * diff.x + diff.z * diff.z);
        float beamYaw = (float) (MathHelper.atan2(diff.x, diff.z) * (180.0 / Math.PI));
        float beamPitch = (float) (-MathHelper.atan2(diff.y, horiz) * (180.0 / Math.PI));

        matrices.push();
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(beamYaw));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(beamPitch));
        // Stretch 1-block model along +Z to exact beam distance!
        matrices.scale(-thickness, -thickness, (float) dist);
        matrices.translate(0.0F, -1.25F, 0.0F);

        this.model.setAngles(entity, 0.0F, 0.0F, entity.age + tickDelta, 0.0F, 0.0F);
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(TEXTURE));
        this.model.render(matrices, consumer, LightmapTextureManager.MAX_LIGHT_COORDINATE, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, alpha);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(TitanLaserBeamEntity entity) {
        return TEXTURE;
    }
}
