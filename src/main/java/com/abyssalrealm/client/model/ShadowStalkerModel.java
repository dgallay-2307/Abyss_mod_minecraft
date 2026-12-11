package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.ShadowStalkerEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class ShadowStalkerModel extends EntityModel<ShadowStalkerEntity> {
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;
	public ShadowStalkerModel(ModelPart root) {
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
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, -7.0F, -3.0F, 6.0F, 7.0F, 6.0F, new Dilation(0.0F))
		.uv(24, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 3.0F, 8.0F, new Dilation(0.0F))
		.uv(56, 0).cuboid(-4.0F, -6.0F, 2.0F, 8.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -2.0F, 0.0F));

		ModelPartData horn_l_r1 = head.addChild("horn_l_r1", ModelPartBuilder.create().uv(84, 0).cuboid(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-3.0F, -7.0F, 0.0F, 0.4363F, 0.0F, 0.384F));

		ModelPartData horn_r_r1 = head.addChild("horn_r_r1", ModelPartBuilder.create().uv(76, 0).cuboid(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(3.0F, -7.0F, 0.0F, 0.4363F, 0.0F, -0.384F));

		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(92, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 2.0F, new Dilation(0.0F))
		.uv(100, 0).cuboid(-3.0F, 2.0F, -2.0F, 6.0F, 2.0F, 4.0F, new Dilation(0.0F))
		.uv(0, 15).cuboid(-3.0F, 5.0F, -2.0F, 6.0F, 2.0F, 4.0F, new Dilation(0.0F))
		.uv(20, 15).cuboid(-3.0F, 10.0F, -2.0F, 6.0F, 3.0F, 4.0F, new Dilation(0.0F))
		.uv(40, 15).cuboid(-1.0F, 3.0F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(0.0F))
		.uv(48, 15).cuboid(-5.0F, 0.0F, -3.0F, 10.0F, 2.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -2.0F, 0.0F));

		ModelPartData shroud_back_r1 = body.addChild("shroud_back_r1", ModelPartBuilder.create().uv(80, 15).cuboid(-4.0F, 0.0F, 0.0F, 8.0F, 16.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 2.0F, -0.2094F, 0.0F, 0.0F));

		ModelPartData right_arm = modelPartData.addChild("right_arm", ModelPartBuilder.create().uv(98, 15).cuboid(-1.0F, -1.0F, -2.0F, 3.0F, 3.0F, 4.0F, new Dilation(0.0F))
		.uv(112, 15).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(5.0F, -1.0F, 0.0F));

		ModelPartData r_claw_r1 = right_arm.addChild("r_claw_r1", ModelPartBuilder.create().uv(120, 15).cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 12.0F, -1.0F, 0.3491F, 0.0F, 0.0F));

		ModelPartData left_arm = modelPartData.addChild("left_arm", ModelPartBuilder.create().uv(0, 32).cuboid(-2.0F, -1.0F, -2.0F, 3.0F, 3.0F, 4.0F, new Dilation(0.0F))
		.uv(14, 32).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(-5.0F, -1.0F, 0.0F));

		ModelPartData l_claw_r1 = left_arm.addChild("l_claw_r1", ModelPartBuilder.create().uv(22, 32).cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 12.0F, -1.0F, 0.3491F, 0.0F, 0.0F));

		ModelPartData right_leg = modelPartData.addChild("right_leg", ModelPartBuilder.create().uv(30, 32).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(2.0F, 11.0F, 0.0F));

		ModelPartData left_leg = modelPartData.addChild("left_leg", ModelPartBuilder.create().uv(38, 32).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 13.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(-2.0F, 11.0F, 0.0F));
		return TexturedModelData.of(modelData, 128, 64);
	}
	@Override
	public void setAngles(ShadowStalkerEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F);
		this.head.pitch = headPitch * ((float) Math.PI / 180.0F);
		float bob = MathHelper.sin(ageInTicks * 0.14F) * 0.06F;
		this.right_leg.pitch = MathHelper.cos(limbSwing * 0.6662F) * 1.1F * limbSwingAmount;
		this.left_leg.pitch = MathHelper.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.1F * limbSwingAmount;
		this.right_arm.pitch = -0.75F + MathHelper.cos(limbSwing * 0.6662F + (float) Math.PI) * 0.6F * limbSwingAmount + bob;
		this.left_arm.pitch = -0.75F + MathHelper.cos(limbSwing * 0.6662F) * 0.6F * limbSwingAmount - bob;
		if (this.handSwingProgress > 0.0F) {
			float swing = MathHelper.sin(this.handSwingProgress * (float) Math.PI);
			this.right_arm.pitch -= swing * 1.2F;
			this.left_arm.pitch -= swing * 0.9F;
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