package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.CrystalSentinelEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class CrystalSentinelModel extends EntityModel<CrystalSentinelEntity> {
	private final ModelPart head;
	private final ModelPart core;
	private final ModelPart upper_ring;
	private final ModelPart lower_ring;
	public CrystalSentinelModel(ModelPart root) {
		this.head = root.getChild("head");
		this.core = root.getChild("core");
		this.upper_ring = root.getChild("upper_ring");
		this.lower_ring = root.getChild("lower_ring");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.0F))
		.uv(32, 0).cuboid(-2.0F, -9.0F, -2.0F, 4.0F, 5.0F, 4.0F, new Dilation(0.0F))
		.uv(48, 0).cuboid(-2.0F, 4.0F, -2.0F, 4.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 3.0F, 0.0F));

		ModelPartData fin_l_r1 = head.addChild("fin_l_r1", ModelPartBuilder.create().uv(72, 0).cuboid(-2.0F, -3.0F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

		ModelPartData fin_r_r1 = head.addChild("fin_r_r1", ModelPartBuilder.create().uv(64, 0).cuboid(0.0F, -3.0F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3491F));

		ModelPartData core = modelPartData.addChild("core", ModelPartBuilder.create().uv(80, 0).cuboid(-2.0F, -4.0F, -2.0F, 4.0F, 9.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 13.0F, 0.0F));

		ModelPartData arcane_collar_r1 = core.addChild("arcane_collar_r1", ModelPartBuilder.create().uv(96, 0).cuboid(-3.0F, -1.0F, -3.0F, 6.0F, 2.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -2.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		ModelPartData upper_ring = modelPartData.addChild("upper_ring", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 7.0F, 0.0F));

		ModelPartData u_shard_3_r1 = upper_ring.addChild("u_shard_3_r1", ModelPartBuilder.create().uv(16, 16).cuboid(-1.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(6.0F, 0.0F, -6.0F, -0.2618F, -0.7854F, -0.2618F));

		ModelPartData u_shard_2_r1 = upper_ring.addChild("u_shard_2_r1", ModelPartBuilder.create().uv(8, 16).cuboid(-1.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-6.0F, 0.0F, -6.0F, -0.2618F, -0.7854F, 0.2618F));

		ModelPartData u_shard_1_r1 = upper_ring.addChild("u_shard_1_r1", ModelPartBuilder.create().uv(0, 16).cuboid(-1.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(6.0F, 0.0F, 6.0F, 0.2618F, -0.7854F, -0.2618F));

		ModelPartData u_shard_0_r1 = upper_ring.addChild("u_shard_0_r1", ModelPartBuilder.create().uv(120, 0).cuboid(-1.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-6.0F, 0.0F, 6.0F, 0.2618F, -0.7854F, 0.2618F));

		ModelPartData lower_ring = modelPartData.addChild("lower_ring", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 15.0F, 0.0F));

		ModelPartData l_shard_3_r1 = lower_ring.addChild("l_shard_3_r1", ModelPartBuilder.create().uv(48, 16).cuboid(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, -6.0F, -0.2443F, 0.0F, 0.0F));

		ModelPartData l_shard_2_r1 = lower_ring.addChild("l_shard_2_r1", ModelPartBuilder.create().uv(40, 16).cuboid(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 6.0F, 0.2443F, 0.0F, 0.0F));

		ModelPartData l_shard_1_r1 = lower_ring.addChild("l_shard_1_r1", ModelPartBuilder.create().uv(32, 16).cuboid(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(6.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.2443F));

		ModelPartData l_shard_0_r1 = lower_ring.addChild("l_shard_0_r1", ModelPartBuilder.create().uv(24, 16).cuboid(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-6.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.2443F));
		return TexturedModelData.of(modelData, 128, 64);
	}
	@Override
	public void setAngles(CrystalSentinelEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F);
		this.head.pitch = headPitch * ((float) Math.PI / 180.0F);
		float hover = MathHelper.sin(ageInTicks * 0.12F) * 1.4F;
		this.head.pivotY = 3.0F + hover;
		this.core.pivotY = 13.0F + hover * 0.7F;
		this.core.yaw = ageInTicks * 0.05F;
		this.upper_ring.yaw = ageInTicks * 0.14F;
		this.upper_ring.pivotY = 7.0F + MathHelper.sin(ageInTicks * 0.16F) * 1.2F;
		this.lower_ring.yaw = -ageInTicks * 0.18F;
		this.lower_ring.pivotY = 15.0F - MathHelper.sin(ageInTicks * 0.16F) * 1.2F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		core.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		upper_ring.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		lower_ring.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}