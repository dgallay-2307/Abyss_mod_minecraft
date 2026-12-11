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
public class VoidSingularityModel<T extends Entity> extends EntityModel<T> {
	private final ModelPart core;
	private final ModelPart disk_outer;
	private final ModelPart disk_inner;
	public VoidSingularityModel(ModelPart root) {
		this.core = root.getChild("core");
		this.disk_outer = root.getChild("disk_outer");
		this.disk_inner = root.getChild("disk_inner");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData core = modelPartData.addChild("core", ModelPartBuilder.create().uv(0, 0).cuboid(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 12.0F, 0.0F));

		ModelPartData horizon_b_r1 = core.addChild("horizon_b_r1", ModelPartBuilder.create().uv(40, 0).cuboid(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		ModelPartData disk_outer = modelPartData.addChild("disk_outer", ModelPartBuilder.create().uv(76, 0).cuboid(-11.0F, -0.8F, -12.0F, 22.0F, 1.6F, 4.0F, new Dilation(0.0F))
		.uv(0, 20).cuboid(-11.0F, -0.8F, 8.0F, 22.0F, 1.6F, 4.0F, new Dilation(0.0F))
		.uv(52, 20).cuboid(-12.0F, -0.8F, -8.0F, 4.0F, 1.6F, 16.0F, new Dilation(0.0F))
		.uv(0, 37).cuboid(8.0F, -0.8F, -8.0F, 4.0F, 1.6F, 16.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 12.0F, 0.0F));

		ModelPartData disk_inner = modelPartData.addChild("disk_inner", ModelPartBuilder.create().uv(40, 37).cuboid(-8.0F, -0.6F, -9.0F, 16.0F, 1.2F, 2.5F, new Dilation(0.0F))
		.uv(76, 37).cuboid(-8.0F, -0.6F, 6.5F, 16.0F, 1.2F, 2.5F, new Dilation(0.0F))
		.uv(0, 54).cuboid(-9.0F, -0.6F, -6.5F, 2.5F, 1.2F, 13.0F, new Dilation(0.0F))
		.uv(30, 54).cuboid(6.5F, -0.6F, -6.5F, 2.5F, 1.2F, 13.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 12.0F, 0.0F, -0.733F, 0.0F, 0.4887F));
		return TexturedModelData.of(modelData, 128, 128);
	}
	@Override
	public void setAngles(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.core.yaw = ageInTicks * 0.08F;
		this.disk_outer.yaw = ageInTicks * 0.32F;
		this.disk_outer.pitch = MathHelper.sin(ageInTicks * 0.1F) * 0.2F;
		this.disk_inner.yaw = -ageInTicks * 0.45F;
		this.disk_inner.roll = ageInTicks * 0.25F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		core.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		disk_outer.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		disk_inner.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}