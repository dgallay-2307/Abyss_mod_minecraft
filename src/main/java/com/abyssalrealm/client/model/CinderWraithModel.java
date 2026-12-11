package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.CinderWraithEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class CinderWraithModel extends EntityModel<CinderWraithEntity> {
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart ash_ring;
	public CinderWraithModel(ModelPart root) {
		this.head = root.getChild("head");
		this.body = root.getChild("body");
		this.ash_ring = root.getChild("ash_ring");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-4.00F, -5.00F, -4.00F, 8.00F, 8.00F, 8.00F, new Dilation(0.00F))
			.uv(32, 0).cuboid(-2.00F, -8.00F, -2.00F, 4.00F, 3.00F, 4.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 2.00F, 0.00F));
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create()
			.uv(0, 16).cuboid(-3.50F, -5.00F, -2.50F, 7.00F, 9.00F, 5.00F, new Dilation(0.00F))
			.uv(24, 16).cuboid(-1.50F, -3.00F, -3.00F, 3.00F, 4.00F, 3.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 10.00F, 0.00F));
		body.addChild("wisp_tail_r0", ModelPartBuilder.create().uv(36, 16).cuboid(-2.50F, 0.00F, -2.00F, 5.00F, 6.00F, 4.00F, new Dilation(0.00F)), ModelTransform.of(0.00F, 4.00F, 0.00F, -0.2618F, -0.0000F, 0.0000F));
		ModelPartData ash_ring = modelPartData.addChild("ash_ring", ModelPartBuilder.create(), ModelTransform.pivot(0.00F, 10.00F, 0.00F));
		ash_ring.addChild("cinder_0_r0", ModelPartBuilder.create().uv(54, 16).cuboid(-1.00F, -2.00F, -1.00F, 2.00F, 4.00F, 2.00F, new Dilation(0.00F)), ModelTransform.of(-7.00F, 0.00F, 0.00F, -0.2618F, -0.0000F, 0.2618F));
		ash_ring.addChild("cinder_1_r1", ModelPartBuilder.create().uv(0, 30).cuboid(-1.00F, -2.00F, -1.00F, 2.00F, 4.00F, 2.00F, new Dilation(0.00F)), ModelTransform.of(7.00F, 0.00F, 0.00F, -0.2618F, -0.0000F, 0.2618F));
		ash_ring.addChild("cinder_2_r2", ModelPartBuilder.create().uv(8, 30).cuboid(-1.00F, -2.00F, -1.00F, 2.00F, 4.00F, 2.00F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 7.00F, -0.2618F, -0.0000F, 0.2618F));
		ash_ring.addChild("cinder_3_r3", ModelPartBuilder.create().uv(16, 30).cuboid(-1.00F, -2.00F, -1.00F, 2.00F, 4.00F, 2.00F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, -7.00F, -0.2618F, -0.0000F, 0.2618F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(CinderWraithEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F);
		float bob = MathHelper.sin(ageInTicks * 0.14F) * 1.4F;
		this.head.pivotY = 2.0F + bob;
		this.body.pivotY = 10.0F + bob;
		this.ash_ring.yaw = ageInTicks * 0.18F;
		this.ash_ring.pivotY = 10.0F + bob;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		ash_ring.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
