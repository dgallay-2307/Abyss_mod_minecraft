package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.RockColossusEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class RockColossusModel extends EntityModel<RockColossusEntity> {
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;
	public RockColossusModel(ModelPart root) {
		this.head = root.getChild("head");
		this.body = root.getChild("body");
		this.right_arm = root.getChild("right_arm");
		this.left_arm = root.getChild("left_arm");
		this.right_leg = root.getChild("right_leg");
		this.left_leg = root.getChild("left_leg");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 9.0F, 8.0F, new Dilation(0.0F))
		.uv(32, 0).cuboid(-1.0F, -11.0F, -1.0F, 2.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -10.0F, -3.0F));

		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(40, 0).cuboid(-9.0F, -17.0F, -5.0F, 18.0F, 13.0F, 11.0F, new Dilation(0.0F))
		.uv(0, 24).cuboid(-6.0F, -4.0F, -4.0F, 12.0F, 6.0F, 8.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 6.0F, 0.0F));

		ModelPartData shoulder_l_r1 = body.addChild("shoulder_l_r1", ModelPartBuilder.create().uv(74, 24).cuboid(-4.0F, -4.0F, -5.0F, 7.0F, 8.0F, 10.0F, new Dilation(0.0F)), ModelTransform.of(-10.0F, -16.0F, 0.0F, 0.0F, 0.0F, 0.2094F));

		ModelPartData shoulder_r_r1 = body.addChild("shoulder_r_r1", ModelPartBuilder.create().uv(40, 24).cuboid(-3.0F, -4.0F, -5.0F, 7.0F, 8.0F, 10.0F, new Dilation(0.0F)), ModelTransform.of(10.0F, -16.0F, 0.0F, 0.0F, 0.0F, -0.2094F));

		ModelPartData right_arm = modelPartData.addChild("right_arm", ModelPartBuilder.create().uv(0, 42).cuboid(-2.0F, 0.0F, -3.0F, 5.0F, 12.0F, 6.0F, new Dilation(0.0F))
		.uv(22, 42).cuboid(-1.0F, 11.0F, -2.0F, 3.0F, 3.0F, 4.0F, new Dilation(0.0F))
		.uv(36, 42).cuboid(-2.0F, 13.0F, -4.0F, 6.0F, 12.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(11.0F, -7.0F, 0.0F));

		ModelPartData left_arm = modelPartData.addChild("left_arm", ModelPartBuilder.create().uv(62, 42).cuboid(-3.0F, 0.0F, -3.0F, 5.0F, 12.0F, 6.0F, new Dilation(0.0F))
		.uv(84, 42).cuboid(-2.0F, 11.0F, -2.0F, 3.0F, 3.0F, 4.0F, new Dilation(0.0F))
		.uv(98, 42).cuboid(-4.0F, 13.0F, -4.0F, 6.0F, 12.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(-11.0F, -7.0F, 0.0F));

		ModelPartData right_leg = modelPartData.addChild("right_leg", ModelPartBuilder.create().uv(0, 61).cuboid(-3.0F, 0.0F, -4.0F, 6.0F, 16.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(5.0F, 8.0F, 0.0F));

		ModelPartData left_leg = modelPartData.addChild("left_leg", ModelPartBuilder.create().uv(26, 61).cuboid(-3.0F, 0.0F, -4.0F, 6.0F, 16.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(-5.0F, 8.0F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}
	@Override
	public void setAngles(RockColossusEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F);
		this.head.pitch = headPitch * ((float) Math.PI / 180.0F);
		this.right_leg.pitch = MathHelper.cos(limbSwing * 0.6F) * 0.9F * limbSwingAmount;
		this.left_leg.pitch = MathHelper.cos(limbSwing * 0.6F + (float) Math.PI) * 0.9F * limbSwingAmount;
		this.body.roll = MathHelper.cos(limbSwing * 0.6F) * 0.05F * limbSwingAmount;
		if (this.handSwingProgress > 0.0F) {
			float smash = MathHelper.sin(this.handSwingProgress * (float) Math.PI);
			this.right_arm.pitch = -2.0F * smash;
			this.left_arm.pitch = -2.0F * smash;
		} else {
			this.right_arm.pitch = MathHelper.cos(limbSwing * 0.6F + (float) Math.PI) * 0.7F * limbSwingAmount;
			this.left_arm.pitch = MathHelper.cos(limbSwing * 0.6F) * 0.7F * limbSwingAmount;
		}
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_arm.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_arm.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_leg.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_leg.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}