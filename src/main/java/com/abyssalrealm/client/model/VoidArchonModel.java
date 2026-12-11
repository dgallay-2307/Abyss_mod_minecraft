package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.boss.VoidArchonBossEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class VoidArchonModel extends EntityModel<VoidArchonBossEntity> {
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart cape;
	private final ModelPart right_arm;
	private final ModelPart void_greatsword;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;
	public VoidArchonModel(ModelPart root) {
		this.head = root.getChild("head");
		this.body = root.getChild("body");
		this.cape = root.getChild("cape");
		this.right_arm = root.getChild("right_arm");
		this.void_greatsword = this.right_arm.getChild("void_greatsword");
		this.left_arm = root.getChild("left_arm");
		this.right_leg = root.getChild("right_leg");
		this.left_leg = root.getChild("left_leg");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.0F))
		.uv(32, 0).cuboid(-1.0F, -14.0F, -4.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -11.0F, 0.0F));

		ModelPartData crown_back_l_r1 = head.addChild("crown_back_l_r1", ModelPartBuilder.create().uv(64, 0).cuboid(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-3.0F, -7.0F, 2.0F, -0.3491F, 0.0F, 0.3142F));

		ModelPartData crown_back_r_r1 = head.addChild("crown_back_r_r1", ModelPartBuilder.create().uv(56, 0).cuboid(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(3.0F, -7.0F, 2.0F, -0.3491F, 0.0F, -0.3142F));

		ModelPartData crown_horn_l_r1 = head.addChild("crown_horn_l_r1", ModelPartBuilder.create().uv(48, 0).cuboid(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, -7.0F, -2.0F, 0.2618F, 0.0F, 0.4363F));

		ModelPartData crown_horn_r_r1 = head.addChild("crown_horn_r_r1", ModelPartBuilder.create().uv(40, 0).cuboid(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(4.0F, -7.0F, -2.0F, 0.2618F, 0.0F, -0.4363F));

		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(72, 0).cuboid(-6.0F, -15.0F, -4.0F, 12.0F, 15.0F, 7.0F, new Dilation(0.0F))
		.uv(186, 0).cuboid(-3.0F, -1.0F, -4.0F, 6.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 4.0F, 0.0F));

		ModelPartData tasset_l_r1 = body.addChild("tasset_l_r1", ModelPartBuilder.create().uv(164, 0).cuboid(-2.0F, 0.0F, -4.0F, 4.0F, 7.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(-5.0F, -1.0F, 0.0F, 0.0F, 0.0F, -0.2094F));

		ModelPartData tasset_r_r1 = body.addChild("tasset_r_r1", ModelPartBuilder.create().uv(142, 0).cuboid(-2.0F, 0.0F, -4.0F, 4.0F, 7.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(5.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.2094F));

		ModelPartData collar_back_r1 = body.addChild("collar_back_r1", ModelPartBuilder.create().uv(110, 0).cuboid(-7.0F, -5.0F, -1.0F, 14.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -15.0F, 2.0F, -0.2618F, 0.0F, 0.0F));

		ModelPartData cape = modelPartData.addChild("cape", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -10.0F, 3.0F));

		ModelPartData royal_cape_r1 = cape.addChild("royal_cape_r1", ModelPartBuilder.create().uv(202, 0).cuboid(-6.0F, 0.0F, 0.0F, 12.0F, 25.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, -0.2443F, 0.0F, 0.0F));

		ModelPartData right_arm = modelPartData.addChild("right_arm", ModelPartBuilder.create().uv(38, 26).cuboid(-2.0F, 1.0F, -3.0F, 5.0F, 14.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(8.0F, -9.0F, 0.0F));

		ModelPartData r_pauldron_spike_r1 = right_arm.addChild("r_pauldron_spike_r1", ModelPartBuilder.create().uv(30, 26).cuboid(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(4.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

		ModelPartData r_pauldron_r1 = right_arm.addChild("r_pauldron_r1", ModelPartBuilder.create().uv(0, 26).cuboid(-3.0F, -3.0F, -4.0F, 7.0F, 6.0F, 8.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, -1.0F, 0.0F, 0.0F, 0.0F, -0.3142F));

		ModelPartData void_greatsword = right_arm.addChild("void_greatsword", ModelPartBuilder.create().uv(58, 26).cuboid(-1.5F, -1.0F, 4.0F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F))
		.uv(70, 26).cuboid(-0.5F, -1.0F, -3.0F, 1.0F, 2.0F, 7.0F, new Dilation(0.0F))
		.uv(86, 26).cuboid(-3.5F, -3.0F, -5.0F, 7.0F, 6.0F, 2.0F, new Dilation(0.0F))
		.uv(104, 26).cuboid(-1.5F, -2.0F, -6.0F, 3.0F, 3.0F, 4.0F, new Dilation(0.0F))
		.uv(118, 26).cuboid(-0.5F, -1.0F, -27.0F, 1.0F, 2.0F, 22.0F, new Dilation(0.0F))
		.uv(164, 26).cuboid(-1.5F, -3.0F, -28.0F, 3.0F, 6.0F, 23.0F, new Dilation(0.0F))
		.uv(216, 26).cuboid(-0.5F, -2.0F, -33.0F, 1.0F, 4.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, 13.0F, -2.0F, -0.6109F, 0.0F, 0.0F));

		ModelPartData left_arm = modelPartData.addChild("left_arm", ModelPartBuilder.create().uv(38, 55).cuboid(-3.0F, 1.0F, -3.0F, 5.0F, 14.0F, 5.0F, new Dilation(0.0F))
		.uv(58, 55).cuboid(-4.0F, 6.0F, -4.0F, 2.0F, 7.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(-8.0F, -9.0F, 0.0F));

		ModelPartData l_pauldron_spike_r1 = left_arm.addChild("l_pauldron_spike_r1", ModelPartBuilder.create().uv(30, 55).cuboid(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

		ModelPartData l_pauldron_r1 = left_arm.addChild("l_pauldron_r1", ModelPartBuilder.create().uv(0, 55).cuboid(-4.0F, -3.0F, -4.0F, 7.0F, 6.0F, 8.0F, new Dilation(0.0F)), ModelTransform.of(-1.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.3142F));

		ModelPartData right_leg = modelPartData.addChild("right_leg", ModelPartBuilder.create().uv(74, 55).cuboid(-2.0F, 0.0F, -3.0F, 5.0F, 20.0F, 6.0F, new Dilation(0.0F))
		.uv(96, 55).cuboid(-1.0F, 7.0F, -4.0F, 3.0F, 4.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(3.0F, 4.0F, 0.0F));

		ModelPartData left_leg = modelPartData.addChild("left_leg", ModelPartBuilder.create().uv(104, 55).cuboid(-3.0F, 0.0F, -3.0F, 5.0F, 20.0F, 6.0F, new Dilation(0.0F))
		.uv(126, 55).cuboid(-2.0F, 7.0F, -4.0F, 3.0F, 4.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(-3.0F, 4.0F, 0.0F));
		return TexturedModelData.of(modelData, 256, 128);
	}
	@Override
	public void setAngles(VoidArchonBossEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F);
		this.head.pitch = headPitch * ((float) Math.PI / 180.0F);
		this.right_leg.pitch = MathHelper.cos(limbSwing * 0.6F) * 0.8F * limbSwingAmount;
		this.left_leg.pitch = MathHelper.cos(limbSwing * 0.6F + (float) Math.PI) * 0.8F * limbSwingAmount;
		this.cape.pitch = 0.22F + limbSwingAmount * 0.45F + MathHelper.sin(ageInTicks * 0.1F) * 0.06F;
		float idleRaise = -0.35F + MathHelper.sin(ageInTicks * 0.08F) * 0.06F;
		this.left_arm.pitch = MathHelper.cos(limbSwing * 0.6F) * 0.6F * limbSwingAmount;
		if (this.handSwingProgress > 0.0F) {
			float swing = MathHelper.sin(this.handSwingProgress * (float) Math.PI);
			this.right_arm.pitch = -1.9F + swing * 2.4F;
		} else {
			this.right_arm.pitch = idleRaise + MathHelper.cos(limbSwing * 0.6F + (float) Math.PI) * 0.45F * limbSwingAmount;
		}
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		cape.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_arm.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_arm.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_leg.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_leg.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}