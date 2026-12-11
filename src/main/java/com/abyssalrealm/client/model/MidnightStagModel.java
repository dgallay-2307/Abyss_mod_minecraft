package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.MidnightStagEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class MidnightStagModel extends EntityModel<MidnightStagEntity> {
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart leg_fl;
	private final ModelPart leg_fr;
	private final ModelPart leg_bl;
	private final ModelPart leg_br;
	public MidnightStagModel(ModelPart root) {
		this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.leg_fl = root.getChild("leg_fl");
		this.leg_fr = root.getChild("leg_fr");
		this.leg_bl = root.getChild("leg_bl");
		this.leg_br = root.getChild("leg_br");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-4.00F, -5.00F, -8.00F, 8.00F, 7.00F, 16.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 10.00F, 0.00F));
		body.addChild("tail_r0", ModelPartBuilder.create().uv(48, 0).cuboid(-1.00F, -1.00F, 0.00F, 2.00F, 3.00F, 2.00F, new Dilation(0.00F)), ModelTransform.of(0.00F, -4.00F, 8.00F, 0.4363F, -0.0000F, 0.0000F));
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create()
			.uv(72, 0).cuboid(-2.50F, -11.00F, -5.00F, 5.00F, 5.00F, 6.00F, new Dilation(0.00F))
			.uv(94, 0).cuboid(-1.50F, -9.00F, -8.00F, 3.00F, 3.00F, 3.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 6.00F, -7.00F));
		head.addChild("neck_r0", ModelPartBuilder.create().uv(56, 0).cuboid(-2.00F, -7.00F, -2.00F, 4.00F, 8.00F, 4.00F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.2618F, -0.0000F, 0.0000F));
		head.addChild("antler_l1_r1", ModelPartBuilder.create().uv(106, 0).cuboid(-0.50F, -6.00F, -0.50F, 1.00F, 6.00F, 1.00F, new Dilation(0.00F)), ModelTransform.of(-2.00F, -10.00F, -1.50F, 0.2618F, -0.0000F, 0.3840F));
		head.addChild("antler_l2_r2", ModelPartBuilder.create().uv(110, 0).cuboid(-0.50F, -5.00F, -0.50F, 1.00F, 5.00F, 1.00F, new Dilation(0.00F)), ModelTransform.of(-3.50F, -14.00F, -1.50F, 0.4363F, -0.0000F, 0.6109F));
		head.addChild("antler_r1_r3", ModelPartBuilder.create().uv(114, 0).cuboid(-0.50F, -6.00F, -0.50F, 1.00F, 6.00F, 1.00F, new Dilation(0.00F)), ModelTransform.of(2.00F, -10.00F, -1.50F, 0.2618F, -0.0000F, -0.3840F));
		head.addChild("antler_r2_r4", ModelPartBuilder.create().uv(118, 0).cuboid(-0.50F, -5.00F, -0.50F, 1.00F, 5.00F, 1.00F, new Dilation(0.00F)), ModelTransform.of(3.50F, -14.00F, -1.50F, 0.4363F, -0.0000F, -0.6109F));
		ModelPartData leg_fl = modelPartData.addChild("leg_fl", ModelPartBuilder.create()
			.uv(0, 23).cuboid(-1.00F, 0.00F, -1.00F, 2.00F, 10.00F, 2.00F, new Dilation(0.00F))
			.uv(8, 23).cuboid(-1.00F, 10.00F, -1.00F, 2.00F, 2.00F, 2.00F, new Dilation(0.00F)), ModelTransform.pivot(-2.50F, 12.00F, -6.00F));
		ModelPartData leg_fr = modelPartData.addChild("leg_fr", ModelPartBuilder.create()
			.uv(16, 23).cuboid(-1.00F, 0.00F, -1.00F, 2.00F, 10.00F, 2.00F, new Dilation(0.00F))
			.uv(24, 23).cuboid(-1.00F, 10.00F, -1.00F, 2.00F, 2.00F, 2.00F, new Dilation(0.00F)), ModelTransform.pivot(2.50F, 12.00F, -6.00F));
		ModelPartData leg_bl = modelPartData.addChild("leg_bl", ModelPartBuilder.create()
			.uv(32, 23).cuboid(-1.00F, 0.00F, -1.00F, 2.00F, 10.00F, 2.00F, new Dilation(0.00F))
			.uv(40, 23).cuboid(-1.00F, 10.00F, -1.00F, 2.00F, 2.00F, 2.00F, new Dilation(0.00F)), ModelTransform.pivot(-2.50F, 12.00F, 6.00F));
		ModelPartData leg_br = modelPartData.addChild("leg_br", ModelPartBuilder.create()
			.uv(48, 23).cuboid(-1.00F, 0.00F, -1.00F, 2.00F, 10.00F, 2.00F, new Dilation(0.00F))
			.uv(56, 23).cuboid(-1.00F, 10.00F, -1.00F, 2.00F, 2.00F, 2.00F, new Dilation(0.00F)), ModelTransform.pivot(2.50F, 12.00F, 6.00F));
		return TexturedModelData.of(modelData, 128, 64);
	}
	@Override
	public void setAngles(MidnightStagEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F) * 0.7F;
		this.head.pitch = headPitch * ((float) Math.PI / 180.0F) * 0.7F;
		this.leg_fl.pitch = MathHelper.cos(limbSwing * 0.6662F) * 1.1F * limbSwingAmount;
		this.leg_br.pitch = MathHelper.cos(limbSwing * 0.6662F) * 1.1F * limbSwingAmount;
		this.leg_fr.pitch = MathHelper.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.1F * limbSwingAmount;
		this.leg_bl.pitch = MathHelper.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.1F * limbSwingAmount;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_fl.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_fr.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_bl.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_br.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
