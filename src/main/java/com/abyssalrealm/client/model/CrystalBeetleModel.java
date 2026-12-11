package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.CrystalBeetleEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class CrystalBeetleModel extends EntityModel<CrystalBeetleEntity> {
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart leg_l0;
	private final ModelPart leg_r0;
	private final ModelPart leg_l1;
	private final ModelPart leg_r1;
	private final ModelPart leg_l2;
	private final ModelPart leg_r2;
	public CrystalBeetleModel(ModelPart root) {
		this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.leg_l0 = root.getChild("leg_l0");
		this.leg_r0 = root.getChild("leg_r0");
		this.leg_l1 = root.getChild("leg_l1");
		this.leg_r1 = root.getChild("leg_r1");
		this.leg_l2 = root.getChild("leg_l2");
		this.leg_r2 = root.getChild("leg_r2");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-4.50F, -4.00F, -5.00F, 9.00F, 5.00F, 11.00F, new Dilation(0.00F))
			.uv(40, 0).cuboid(-2.00F, -6.50F, -3.00F, 4.00F, 2.50F, 7.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 20.00F, 0.00F));
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create()
			.uv(0, 16).cuboid(-3.00F, -2.50F, -3.50F, 6.00F, 4.00F, 3.50F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 20.00F, -5.00F));
		head.addChild("horn_r0", ModelPartBuilder.create().uv(18, 16).cuboid(-1.00F, -1.50F, -3.00F, 2.00F, 2.00F, 3.50F, new Dilation(0.00F)), ModelTransform.of(0.00F, -2.00F, -3.50F, -0.3840F, -0.0000F, 0.0000F));
		ModelPartData leg_l0 = modelPartData.addChild("leg_l0", ModelPartBuilder.create(), ModelTransform.pivot(-4.00F, 21.00F, -3.00F));
		leg_l0.addChild("ll_0_r0", ModelPartBuilder.create().uv(28, 16).cuboid(-2.50F, -0.50F, -0.80F, 2.50F, 3.50F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.0000F, -0.3491F));
		ModelPartData leg_r0 = modelPartData.addChild("leg_r0", ModelPartBuilder.create(), ModelTransform.pivot(4.00F, 21.00F, -3.00F));
		leg_r0.addChild("lr_0_r0", ModelPartBuilder.create().uv(34, 16).cuboid(0.00F, -0.50F, -0.80F, 2.50F, 3.50F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.0000F, 0.3491F));
		ModelPartData leg_l1 = modelPartData.addChild("leg_l1", ModelPartBuilder.create(), ModelTransform.pivot(-4.00F, 21.00F, 0.00F));
		leg_l1.addChild("ll_1_r0", ModelPartBuilder.create().uv(40, 16).cuboid(-2.50F, -0.50F, -0.80F, 2.50F, 3.50F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.0000F, -0.3491F));
		ModelPartData leg_r1 = modelPartData.addChild("leg_r1", ModelPartBuilder.create(), ModelTransform.pivot(4.00F, 21.00F, 0.00F));
		leg_r1.addChild("lr_1_r0", ModelPartBuilder.create().uv(46, 16).cuboid(0.00F, -0.50F, -0.80F, 2.50F, 3.50F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.0000F, 0.3491F));
		ModelPartData leg_l2 = modelPartData.addChild("leg_l2", ModelPartBuilder.create(), ModelTransform.pivot(-4.00F, 21.00F, 3.00F));
		leg_l2.addChild("ll_2_r0", ModelPartBuilder.create().uv(52, 16).cuboid(-2.50F, -0.50F, -0.80F, 2.50F, 3.50F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.0000F, -0.3491F));
		ModelPartData leg_r2 = modelPartData.addChild("leg_r2", ModelPartBuilder.create(), ModelTransform.pivot(4.00F, 21.00F, 3.00F));
		leg_r2.addChild("lr_2_r0", ModelPartBuilder.create().uv(58, 16).cuboid(0.00F, -0.50F, -0.80F, 2.50F, 3.50F, 1.60F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.0000F, 0.3491F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(CrystalBeetleEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F) * 0.4F;
		float s = MathHelper.cos(limbSwing * 1.1F) * 0.55F * limbSwingAmount;
		this.leg_l0.yaw = s; this.leg_l1.yaw = -s; this.leg_l2.yaw = s;
		this.leg_r0.yaw = -s; this.leg_r1.yaw = s; this.leg_r2.yaw = -s;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_l0.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_r0.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_l1.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_r1.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_l2.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_r2.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
