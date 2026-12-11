package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.AshStriderEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class AshStriderModel extends EntityModel<AshStriderEntity> {
	private final ModelPart body;
	private final ModelPart leg_fl;
	private final ModelPart leg_fr;
	private final ModelPart leg_bl;
	private final ModelPart leg_br;
	public AshStriderModel(ModelPart root) {
		this.body = root.getChild("body");
		this.leg_fl = root.getChild("leg_fl");
		this.leg_fr = root.getChild("leg_fr");
		this.leg_bl = root.getChild("leg_bl");
		this.leg_br = root.getChild("leg_br");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-6.00F, -8.00F, -7.00F, 12.00F, 10.00F, 14.00F, new Dilation(0.00F))
			.uv(52, 0).cuboid(-5.00F, -10.00F, -5.00F, 10.00F, 2.00F, 10.00F, new Dilation(0.00F))
			.uv(92, 0).cuboid(-4.00F, 1.50F, -5.00F, 8.00F, 1.50F, 10.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 12.00F, 0.00F));
		ModelPartData leg_fl = modelPartData.addChild("leg_fl", ModelPartBuilder.create()
			.uv(0, 24).cuboid(-2.00F, 0.00F, -2.00F, 4.00F, 10.00F, 4.00F, new Dilation(0.00F)), ModelTransform.pivot(-4.00F, 14.00F, -4.00F));
		ModelPartData leg_fr = modelPartData.addChild("leg_fr", ModelPartBuilder.create()
			.uv(16, 24).cuboid(-2.00F, 0.00F, -2.00F, 4.00F, 10.00F, 4.00F, new Dilation(0.00F)), ModelTransform.pivot(4.00F, 14.00F, -4.00F));
		ModelPartData leg_bl = modelPartData.addChild("leg_bl", ModelPartBuilder.create()
			.uv(32, 24).cuboid(-2.00F, 0.00F, -2.00F, 4.00F, 10.00F, 4.00F, new Dilation(0.00F)), ModelTransform.pivot(-4.00F, 14.00F, 4.00F));
		ModelPartData leg_br = modelPartData.addChild("leg_br", ModelPartBuilder.create()
			.uv(48, 24).cuboid(-2.00F, 0.00F, -2.00F, 4.00F, 10.00F, 4.00F, new Dilation(0.00F)), ModelTransform.pivot(4.00F, 14.00F, 4.00F));
		return TexturedModelData.of(modelData, 128, 64);
	}
	@Override
	public void setAngles(AshStriderEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.leg_fl.pitch = MathHelper.cos(limbSwing * 0.6F) * 0.9F * limbSwingAmount;
		this.leg_br.pitch = MathHelper.cos(limbSwing * 0.6F) * 0.9F * limbSwingAmount;
		this.leg_fr.pitch = MathHelper.cos(limbSwing * 0.6F + (float) Math.PI) * 0.9F * limbSwingAmount;
		this.leg_bl.pitch = MathHelper.cos(limbSwing * 0.6F + (float) Math.PI) * 0.9F * limbSwingAmount;
		this.body.roll = MathHelper.cos(limbSwing * 0.6F) * 0.06F * limbSwingAmount;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_fl.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_fr.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_bl.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_br.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
