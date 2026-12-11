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
public class CrystalSpikeModel<T extends Entity> extends EntityModel<T> {
	private final ModelPart spikes;
	public CrystalSpikeModel(ModelPart root) {
		this.spikes = root.getChild("spikes");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData spikes = modelPartData.addChild("spikes", ModelPartBuilder.create().uv(0, 0).cuboid(-6.0F, -2.0F, -6.0F, 12.0F, 2.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData side_spike_3_r1 = spikes.addChild("side_spike_3_r1", ModelPartBuilder.create().uv(0, 19).cuboid(-2.0F, -13.0F, -2.0F, 4.0F, 13.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 4.0F, -0.4189F, 0.0F, 0.0F));

		ModelPartData side_spike_2_r1 = spikes.addChild("side_spike_2_r1", ModelPartBuilder.create().uv(112, 0).cuboid(-2.0F, -14.0F, -2.0F, 4.0F, 14.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(4.0F, 0.0F, -1.0F, -0.1745F, 0.0F, 0.384F));

		ModelPartData side_spike_1_r1 = spikes.addChild("side_spike_1_r1", ModelPartBuilder.create().uv(96, 0).cuboid(-2.0F, -15.0F, -2.0F, 4.0F, 15.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4189F));

		ModelPartData main_spire_tip_r1 = spikes.addChild("main_spire_tip_r1", ModelPartBuilder.create().uv(88, 0).cuboid(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(0.0F))
		.uv(72, 0).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, new Dilation(0.0F))
		.uv(48, 0).cuboid(-3.0F, 6.0F, -3.0F, 6.0F, 13.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -20.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}
	@Override
	public void setAngles(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.spikes.yaw = 0.0F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		spikes.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}