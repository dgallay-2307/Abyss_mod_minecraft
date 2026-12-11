package com.abyssalrealm.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class MagmaGlobModel<T extends Entity> extends EntityModel<T> {
	private final ModelPart glob;
	public MagmaGlobModel(ModelPart root) {
		this.glob = root.getChild("glob");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData glob = modelPartData.addChild("glob", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-2.50F, -2.50F, -2.50F, 5.00F, 5.00F, 5.00F, new Dilation(0.00F))
			.uv(16, 10).cuboid(-1.00F, -1.00F, 2.50F, 2.00F, 2.00F, 3.50F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 20.00F, 0.00F));
		glob.addChild("crust_rot_r0", ModelPartBuilder.create().uv(0, 10).cuboid(-2.20F, -2.20F, -2.20F, 4.40F, 4.40F, 4.40F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.7854F, -0.0000F, 0.0000F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.glob.yaw = ageInTicks * 0.35F;
		this.glob.pitch = ageInTicks * 0.28F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		glob.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
