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
public class TitanLaserBeamModel<T extends Entity> extends EntityModel<T> {
	private final ModelPart beam;
	private final ModelPart rings;
	public TitanLaserBeamModel(ModelPart root) {
		this.beam = root.getChild("beam");
		this.rings = root.getChild("rings");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData beam = modelPartData.addChild("beam", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 16.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));

		ModelPartData outer_sheath_r1 = beam.addChild("outer_sheath_r1", ModelPartBuilder.create().uv(38, 0).cuboid(-3.0F, -3.0F, -8.0F, 6.0F, 6.0F, 16.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData rings = modelPartData.addChild("rings", ModelPartBuilder.create().uv(82, 0).cuboid(-4.0F, -5.0F, 2.0F, 8.0F, 1.5F, 1.5F, new Dilation(0.0F))
		.uv(100, 0).cuboid(-4.0F, 3.5F, 2.0F, 8.0F, 1.5F, 1.5F, new Dilation(0.0F))
		.uv(118, 0).cuboid(-5.0F, -3.5F, 2.0F, 1.5F, 7.0F, 1.5F, new Dilation(0.0F))
		.uv(122, 0).cuboid(3.5F, -3.5F, 2.0F, 1.5F, 7.0F, 1.5F, new Dilation(0.0F))
		.uv(0, 22).cuboid(-4.0F, -5.0F, 8.0F, 8.0F, 1.5F, 1.5F, new Dilation(0.0F))
		.uv(18, 22).cuboid(-4.0F, 3.5F, 8.0F, 8.0F, 1.5F, 1.5F, new Dilation(0.0F))
		.uv(36, 22).cuboid(-5.0F, -3.5F, 8.0F, 1.5F, 7.0F, 1.5F, new Dilation(0.0F))
		.uv(40, 22).cuboid(3.5F, -3.5F, 8.0F, 1.5F, 7.0F, 1.5F, new Dilation(0.0F))
		.uv(44, 22).cuboid(-4.0F, -5.0F, 14.0F, 8.0F, 1.5F, 1.5F, new Dilation(0.0F))
		.uv(62, 22).cuboid(-4.0F, 3.5F, 14.0F, 8.0F, 1.5F, 1.5F, new Dilation(0.0F))
		.uv(80, 22).cuboid(-5.0F, -3.5F, 14.0F, 1.5F, 7.0F, 1.5F, new Dilation(0.0F))
		.uv(84, 22).cuboid(3.5F, -3.5F, 14.0F, 1.5F, 7.0F, 1.5F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}
	@Override
	public void setAngles(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.beam.roll = ageInTicks * 0.35F;
		this.rings.roll = -ageInTicks * 0.55F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		beam.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		rings.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}