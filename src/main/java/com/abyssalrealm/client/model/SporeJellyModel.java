package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.SporeJellyEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class SporeJellyModel extends EntityModel<SporeJellyEntity> {
	private final ModelPart bell;
	private final ModelPart tentacle_0;
	private final ModelPart tentacle_1;
	private final ModelPart tentacle_2;
	private final ModelPart tentacle_3;
	public SporeJellyModel(ModelPart root) {
		this.bell = root.getChild("bell");
		this.tentacle_0 = root.getChild("tentacle_0");
		this.tentacle_1 = root.getChild("tentacle_1");
		this.tentacle_2 = root.getChild("tentacle_2");
		this.tentacle_3 = root.getChild("tentacle_3");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData bell = modelPartData.addChild("bell", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-5.00F, -2.00F, -5.00F, 10.00F, 5.00F, 10.00F, new Dilation(0.00F))
			.uv(40, 0).cuboid(-3.00F, -4.00F, -3.00F, 6.00F, 2.00F, 6.00F, new Dilation(0.00F))
			.uv(0, 15).cuboid(-2.00F, -1.00F, -2.00F, 4.00F, 5.00F, 4.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 10.00F, 0.00F));
		ModelPartData tentacle_0 = modelPartData.addChild("tentacle_0", ModelPartBuilder.create()
			.uv(16, 15).cuboid(-0.50F, 0.00F, -0.50F, 1.00F, 6.00F, 1.00F, new Dilation(0.00F))
			.uv(20, 15).cuboid(-0.50F, 6.00F, -0.50F, 1.00F, 4.00F, 1.00F, new Dilation(0.00F)), ModelTransform.pivot(2.50F, 13.00F, -2.50F));
		ModelPartData tentacle_1 = modelPartData.addChild("tentacle_1", ModelPartBuilder.create()
			.uv(24, 15).cuboid(-0.50F, 0.00F, -0.50F, 1.00F, 6.00F, 1.00F, new Dilation(0.00F))
			.uv(28, 15).cuboid(-0.50F, 6.00F, -0.50F, 1.00F, 4.00F, 1.00F, new Dilation(0.00F)), ModelTransform.pivot(-2.50F, 13.00F, -2.50F));
		ModelPartData tentacle_2 = modelPartData.addChild("tentacle_2", ModelPartBuilder.create()
			.uv(32, 15).cuboid(-0.50F, 0.00F, -0.50F, 1.00F, 6.00F, 1.00F, new Dilation(0.00F))
			.uv(36, 15).cuboid(-0.50F, 6.00F, -0.50F, 1.00F, 4.00F, 1.00F, new Dilation(0.00F)), ModelTransform.pivot(2.50F, 13.00F, 2.50F));
		ModelPartData tentacle_3 = modelPartData.addChild("tentacle_3", ModelPartBuilder.create()
			.uv(40, 15).cuboid(-0.50F, 0.00F, -0.50F, 1.00F, 6.00F, 1.00F, new Dilation(0.00F))
			.uv(44, 15).cuboid(-0.50F, 6.00F, -0.50F, 1.00F, 4.00F, 1.00F, new Dilation(0.00F)), ModelTransform.pivot(-2.50F, 13.00F, 2.50F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(SporeJellyEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float pulse = MathHelper.sin(ageInTicks * 0.14F);
		this.bell.pivotY = 10.0F + pulse * 1.4F;
		for (int i = 0; i < 4; i++) {}
		this.tentacle_0.pitch = 0.2F + MathHelper.sin(ageInTicks * 0.18F) * 0.35F;
		this.tentacle_1.pitch = 0.2F + MathHelper.sin(ageInTicks * 0.18F + 1.5F) * 0.35F;
		this.tentacle_2.pitch = -0.2F - MathHelper.sin(ageInTicks * 0.18F + 3.0F) * 0.35F;
		this.tentacle_3.pitch = -0.2F - MathHelper.sin(ageInTicks * 0.18F + 4.5F) * 0.35F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		bell.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tentacle_0.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tentacle_1.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tentacle_2.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tentacle_3.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
