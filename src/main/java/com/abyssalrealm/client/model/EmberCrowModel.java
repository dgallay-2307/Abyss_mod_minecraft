package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.EmberCrowEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class EmberCrowModel extends EntityModel<EmberCrowEntity> {
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart wing_l;
	private final ModelPart wing_r;
	private final ModelPart leg_l;
	private final ModelPart leg_r;
	public EmberCrowModel(ModelPart root) {
		this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.wing_l = root.getChild("wing_l");
		this.wing_r = root.getChild("wing_r");
		this.leg_l = root.getChild("leg_l");
		this.leg_r = root.getChild("leg_r");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-2.00F, -3.00F, -3.00F, 4.00F, 4.00F, 6.50F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 19.00F, 0.00F));
		body.addChild("tail_feathers_r0", ModelPartBuilder.create().uv(20, 0).cuboid(-1.50F, -0.50F, 0.00F, 3.00F, 1.50F, 4.00F, new Dilation(0.00F)), ModelTransform.of(0.00F, -0.50F, 3.50F, 0.2618F, -0.0000F, 0.0000F));
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create()
			.uv(34, 0).cuboid(-2.00F, -3.00F, -3.00F, 4.00F, 3.50F, 4.00F, new Dilation(0.00F))
			.uv(50, 0).cuboid(-0.80F, -1.50F, -5.30F, 1.60F, 1.50F, 2.30F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 16.00F, -2.50F));
		ModelPartData wing_l = modelPartData.addChild("wing_l", ModelPartBuilder.create()
			.uv(0, 10).cuboid(-1.00F, -0.50F, -1.50F, 1.00F, 3.00F, 6.00F, new Dilation(0.00F)), ModelTransform.pivot(-2.00F, 16.50F, -1.00F));
		ModelPartData wing_r = modelPartData.addChild("wing_r", ModelPartBuilder.create()
			.uv(14, 10).cuboid(0.00F, -0.50F, -1.50F, 1.00F, 3.00F, 6.00F, new Dilation(0.00F)), ModelTransform.pivot(2.00F, 16.50F, -1.00F));
		ModelPartData leg_l = modelPartData.addChild("leg_l", ModelPartBuilder.create()
			.uv(28, 10).cuboid(-0.50F, 0.00F, -0.50F, 1.00F, 4.00F, 1.00F, new Dilation(0.00F)), ModelTransform.pivot(-1.00F, 20.00F, 0.00F));
		ModelPartData leg_r = modelPartData.addChild("leg_r", ModelPartBuilder.create()
			.uv(32, 10).cuboid(-0.50F, 0.00F, -0.50F, 1.00F, 4.00F, 1.00F, new Dilation(0.00F)), ModelTransform.pivot(1.00F, 20.00F, 0.00F));
		return TexturedModelData.of(modelData, 64, 32);
	}
	@Override
	public void setAngles(EmberCrowEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F);
		this.head.pitch = headPitch * ((float) Math.PI / 180.0F);
		float flap = entity.isOnGround() ? 0.08F : (0.75F + MathHelper.sin(ageInTicks * 0.9F) * 0.75F);
		this.wing_l.roll = -flap;
		this.wing_r.roll = flap;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		wing_l.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		wing_r.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_l.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_r.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
