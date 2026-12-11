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
public class VoidShockwaveModel<T extends Entity> extends EntityModel<T> {
	private final ModelPart ring;
	public VoidShockwaveModel(ModelPart root) {
		this.ring = root.getChild("ring");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData ring = modelPartData.addChild("ring", ModelPartBuilder.create().uv(0, 0).cuboid(-6.0F, -1.0F, -15.0F, 12.0F, 3.0F, 3.0F, new Dilation(0.0F))
		.uv(30, 0).cuboid(-6.0F, -1.0F, 12.0F, 12.0F, 3.0F, 3.0F, new Dilation(0.0F))
		.uv(60, 0).cuboid(-15.0F, -1.0F, -6.0F, 3.0F, 3.0F, 12.0F, new Dilation(0.0F))
		.uv(90, 0).cuboid(12.0F, -1.0F, -6.0F, 3.0F, 3.0F, 12.0F, new Dilation(0.0F))
		.uv(104, 15).cuboid(-2.0F, -5.0F, -15.0F, 4.0F, 5.0F, 4.0F, new Dilation(0.0F))
		.uv(0, 24).cuboid(-2.0F, -5.0F, 11.0F, 4.0F, 5.0F, 4.0F, new Dilation(0.0F))
		.uv(16, 24).cuboid(-15.0F, -5.0F, -2.0F, 4.0F, 5.0F, 4.0F, new Dilation(0.0F))
		.uv(32, 24).cuboid(11.0F, -5.0F, -2.0F, 4.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.0F, 0.0F));

		ModelPartData seg_sw_r1 = ring.addChild("seg_sw_r1", ModelPartBuilder.create().uv(78, 15).cuboid(-5.0F, -1.5F, 0.0F, 10.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(10.0F, 0.5F, 10.0F, 0.0F, 0.7854F, 0.0F));

		ModelPartData seg_se_r1 = ring.addChild("seg_se_r1", ModelPartBuilder.create().uv(52, 15).cuboid(-5.0F, -1.5F, 0.0F, 10.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-10.0F, 0.5F, 10.0F, 0.0F, -0.7854F, 0.0F));

		ModelPartData seg_nw_r1 = ring.addChild("seg_nw_r1", ModelPartBuilder.create().uv(26, 15).cuboid(-5.0F, -1.5F, -3.0F, 10.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(10.0F, 0.5F, -10.0F, 0.0F, -0.7854F, 0.0F));

		ModelPartData seg_ne_r1 = ring.addChild("seg_ne_r1", ModelPartBuilder.create().uv(0, 15).cuboid(-5.0F, -1.5F, -3.0F, 10.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-10.0F, 0.5F, -10.0F, 0.0F, 0.7854F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}
	@Override
	public void setAngles(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.ring.yaw = ageInTicks * 0.18F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		ring.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}