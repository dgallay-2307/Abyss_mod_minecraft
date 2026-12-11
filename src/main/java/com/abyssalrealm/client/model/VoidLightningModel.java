package com.abyssalrealm.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class VoidLightningModel<T extends Entity> extends EntityModel<T> {
	private final ModelPart bolt;
	public VoidLightningModel(ModelPart root) {
		this.bolt = root.getChild("bolt");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData bolt = modelPartData.addChild("bolt", ModelPartBuilder.create().uv(64, 0).cuboid(-7.0F, -1.5F, -7.0F, 14.0F, 1.5F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData impact_b_r1 = bolt.addChild("impact_b_r1", ModelPartBuilder.create().uv(0, 17).cuboid(-5.5F, -1.0F, -5.5F, 11.0F, 1.5F, 11.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -1.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		ModelPartData arc_2_r1 = bolt.addChild("arc_2_r1", ModelPartBuilder.create().uv(56, 0).cuboid(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, -25.0F, 2.0F, 0.0F, 0.0F, -0.6109F));

		ModelPartData arc_1_r1 = bolt.addChild("arc_1_r1", ModelPartBuilder.create().uv(48, 0).cuboid(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, -13.0F, 0.0F, 0.0F, 0.0F, 0.6109F));

		ModelPartData seg_4_r1 = bolt.addChild("seg_4_r1", ModelPartBuilder.create().uv(36, 0).cuboid(-1.5F, -13.5F, -1.5F, 3.0F, 14.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, -37.5F, 0.0F, -0.1047F, 0.0F, -0.2094F));

		ModelPartData seg_3_r1 = bolt.addChild("seg_3_r1", ModelPartBuilder.create().uv(24, 0).cuboid(-1.5F, -13.5F, -1.5F, 3.0F, 14.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, -25.0F, 2.0F, 0.1745F, 0.0F, 0.2793F));

		ModelPartData seg_2_r1 = bolt.addChild("seg_2_r1", ModelPartBuilder.create().uv(12, 0).cuboid(-1.5F, -13.5F, -1.5F, 3.0F, 14.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(2.5F, -12.5F, 0.0F, -0.1396F, 0.0F, -0.3142F));

		ModelPartData seg_1_r1 = bolt.addChild("seg_1_r1", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5F, -13.5F, -1.5F, 3.0F, 13.5F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2094F));
		return TexturedModelData.of(modelData, 128, 128);
	}
	@Override
	public void setAngles(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.bolt.yaw = (float) Math.floor(ageInTicks * 0.8F) * 1.1F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		bolt.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}