package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.VoidMantaEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class VoidMantaModel extends EntityModel<VoidMantaEntity> {
	private final ModelPart body;
	private final ModelPart wing_l;
	private final ModelPart wing_r;
	private final ModelPart tail;
	public VoidMantaModel(ModelPart root) {
		this.body = root.getChild("body");
		this.wing_l = root.getChild("wing_l");
		this.wing_r = root.getChild("wing_r");
		this.tail = root.getChild("tail");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-4.00F, -2.00F, -8.00F, 8.00F, 4.00F, 15.00F, new Dilation(0.00F))
			.uv(46, 0).cuboid(-1.00F, -4.00F, -4.00F, 2.00F, 2.00F, 8.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 18.00F, 0.00F));
		ModelPartData wing_l = modelPartData.addChild("wing_l", ModelPartBuilder.create()
			.uv(66, 0).cuboid(-9.00F, -1.00F, -6.00F, 9.00F, 2.00F, 12.00F, new Dilation(0.00F))
			.uv(0, 19).cuboid(-16.00F, -0.80F, -4.00F, 7.00F, 1.60F, 8.00F, new Dilation(0.00F)), ModelTransform.pivot(-4.00F, 18.00F, -1.00F));
		ModelPartData wing_r = modelPartData.addChild("wing_r", ModelPartBuilder.create()
			.uv(30, 19).cuboid(0.00F, -1.00F, -6.00F, 9.00F, 2.00F, 12.00F, new Dilation(0.00F))
			.uv(72, 19).cuboid(9.00F, -0.80F, -4.00F, 7.00F, 1.60F, 8.00F, new Dilation(0.00F)), ModelTransform.pivot(4.00F, 18.00F, -1.00F));
		ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create()
			.uv(102, 19).cuboid(-1.00F, -0.80F, 0.00F, 2.00F, 1.60F, 9.00F, new Dilation(0.00F))
			.uv(0, 33).cuboid(-0.50F, -0.50F, 9.00F, 1.00F, 1.00F, 8.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 18.00F, 7.00F));
		return TexturedModelData.of(modelData, 128, 64);
	}
	@Override
	public void setAngles(VoidMantaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float flap = MathHelper.sin(ageInTicks * 0.14F) * 0.38F;
		this.wing_l.roll = flap;
		this.wing_r.roll = -flap;
		this.tail.pitch = MathHelper.sin(ageInTicks * 0.14F - 0.8F) * 0.22F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		wing_l.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		wing_r.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tail.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
