package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.AbyssalFireflyEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class AbyssalFireflyModel extends EntityModel<AbyssalFireflyEntity> {
	private final ModelPart body;
	private final ModelPart wing_l;
	private final ModelPart wing_r;
	public AbyssalFireflyModel(ModelPart root) {
		this.body = root.getChild("body");
		this.wing_l = root.getChild("wing_l");
		this.wing_r = root.getChild("wing_r");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-1.50F, -1.00F, -3.00F, 3.00F, 2.00F, 3.00F, new Dilation(0.00F))
			.uv(12, 0).cuboid(-1.50F, -1.50F, 0.00F, 3.00F, 3.00F, 3.50F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 20.00F, 0.00F));
		ModelPartData wing_l = modelPartData.addChild("wing_l", ModelPartBuilder.create()
			.uv(0, 6).cuboid(-4.00F, -0.50F, -1.50F, 4.00F, 0.50F, 4.00F, new Dilation(0.00F)), ModelTransform.pivot(-1.50F, 19.00F, -1.00F));
		ModelPartData wing_r = modelPartData.addChild("wing_r", ModelPartBuilder.create()
			.uv(16, 6).cuboid(0.00F, -0.50F, -1.50F, 4.00F, 0.50F, 4.00F, new Dilation(0.00F)), ModelTransform.pivot(1.50F, 19.00F, -1.00F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(AbyssalFireflyEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float flap = MathHelper.sin(ageInTicks * 1.35F) * 0.75F;
		this.wing_l.roll = flap;
		this.wing_r.roll = -flap;
		this.body.pivotY = 20.0F + MathHelper.sin(ageInTicks * 0.25F) * 1.2F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		wing_l.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		wing_r.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
