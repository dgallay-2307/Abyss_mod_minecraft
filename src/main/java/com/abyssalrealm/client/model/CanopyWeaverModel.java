package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.CanopyWeaverEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class CanopyWeaverModel extends EntityModel<CanopyWeaverEntity> {
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart leg_l0;
	private final ModelPart leg_l1;
	private final ModelPart leg_l2;
	private final ModelPart leg_l3;
	private final ModelPart leg_r0;
	private final ModelPart leg_r1;
	private final ModelPart leg_r2;
	private final ModelPart leg_r3;
	public CanopyWeaverModel(ModelPart root) {
		this.head = root.getChild("head");
		this.body = root.getChild("body");
		this.leg_l0 = root.getChild("leg_l0");
		this.leg_l1 = root.getChild("leg_l1");
		this.leg_l2 = root.getChild("leg_l2");
		this.leg_l3 = root.getChild("leg_l3");
		this.leg_r0 = root.getChild("leg_r0");
		this.leg_r1 = root.getChild("leg_r1");
		this.leg_r2 = root.getChild("leg_r2");
		this.leg_r3 = root.getChild("leg_r3");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-3.00F, -3.00F, -4.00F, 6.00F, 5.00F, 6.00F, new Dilation(0.00F))
			.uv(24, 0).cuboid(-2.00F, 1.00F, -5.00F, 1.00F, 2.00F, 1.00F, new Dilation(0.00F))
			.uv(28, 0).cuboid(1.00F, 1.00F, -5.00F, 1.00F, 2.00F, 1.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 17.00F, -4.00F));
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create()
			.uv(0, 11).cuboid(-4.50F, -4.00F, -4.00F, 9.00F, 7.00F, 10.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 16.00F, 2.00F));
		ModelPartData leg_l0 = modelPartData.addChild("leg_l0", ModelPartBuilder.create(), ModelTransform.pivot(-3.00F, 17.00F, -3.00F));
		leg_l0.addChild("seg_l0_r0", ModelPartBuilder.create().uv(38, 11).cuboid(-8.00F, -0.60F, -0.80F, 8.00F, 1.60F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.3142F, -0.4887F));
		ModelPartData leg_l1 = modelPartData.addChild("leg_l1", ModelPartBuilder.create(), ModelTransform.pivot(-3.00F, 17.00F, -1.00F));
		leg_l1.addChild("seg_l1_r0", ModelPartBuilder.create().uv(0, 28).cuboid(-8.00F, -0.60F, -0.80F, 8.00F, 1.60F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.1047F, -0.4887F));
		ModelPartData leg_l2 = modelPartData.addChild("leg_l2", ModelPartBuilder.create(), ModelTransform.pivot(-3.00F, 17.00F, 1.00F));
		leg_l2.addChild("seg_l2_r0", ModelPartBuilder.create().uv(18, 28).cuboid(-8.00F, -0.60F, -0.80F, 8.00F, 1.60F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, 0.1047F, -0.4887F));
		ModelPartData leg_l3 = modelPartData.addChild("leg_l3", ModelPartBuilder.create(), ModelTransform.pivot(-3.00F, 17.00F, 3.00F));
		leg_l3.addChild("seg_l3_r0", ModelPartBuilder.create().uv(36, 28).cuboid(-8.00F, -0.60F, -0.80F, 8.00F, 1.60F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, 0.3142F, -0.4887F));
		ModelPartData leg_r0 = modelPartData.addChild("leg_r0", ModelPartBuilder.create(), ModelTransform.pivot(3.00F, 17.00F, -3.00F));
		leg_r0.addChild("seg_r0_r0", ModelPartBuilder.create().uv(0, 30).cuboid(0.00F, -0.60F, -0.80F, 8.00F, 1.60F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, 0.3142F, 0.4887F));
		ModelPartData leg_r1 = modelPartData.addChild("leg_r1", ModelPartBuilder.create(), ModelTransform.pivot(3.00F, 17.00F, -1.00F));
		leg_r1.addChild("seg_r1_r0", ModelPartBuilder.create().uv(18, 30).cuboid(0.00F, -0.60F, -0.80F, 8.00F, 1.60F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, 0.1047F, 0.4887F));
		ModelPartData leg_r2 = modelPartData.addChild("leg_r2", ModelPartBuilder.create(), ModelTransform.pivot(3.00F, 17.00F, 1.00F));
		leg_r2.addChild("seg_r2_r0", ModelPartBuilder.create().uv(36, 30).cuboid(0.00F, -0.60F, -0.80F, 8.00F, 1.60F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.1047F, 0.4887F));
		ModelPartData leg_r3 = modelPartData.addChild("leg_r3", ModelPartBuilder.create(), ModelTransform.pivot(3.00F, 17.00F, 3.00F));
		leg_r3.addChild("seg_r3_r0", ModelPartBuilder.create().uv(0, 32).cuboid(0.00F, -0.60F, -0.80F, 8.00F, 1.60F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.3142F, 0.4887F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(CanopyWeaverEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F) * 0.5F;
		float s1 = MathHelper.cos(limbSwing * 0.9F) * 0.55F * limbSwingAmount;
		float s2 = MathHelper.cos(limbSwing * 0.9F + (float) Math.PI) * 0.55F * limbSwingAmount;
		this.leg_l0.yaw = s1; this.leg_l1.yaw = s2; this.leg_l2.yaw = s1; this.leg_l3.yaw = s2;
		this.leg_r0.yaw = -s2; this.leg_r1.yaw = -s1; this.leg_r2.yaw = -s2; this.leg_r3.yaw = -s1;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_l0.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_l1.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_l2.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_l3.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_r0.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_r1.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_r2.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_r3.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
