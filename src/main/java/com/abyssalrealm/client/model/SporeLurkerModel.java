package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.SporeLurkerEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class SporeLurkerModel extends EntityModel<SporeLurkerEntity> {
	private final ModelPart body;
	private final ModelPart jaw;
	private final ModelPart leg_fl;
	private final ModelPart leg_fr;
	private final ModelPart leg_bl;
	private final ModelPart leg_br;
	public SporeLurkerModel(ModelPart root) {
		this.body = root.getChild("body");
		this.jaw = root.getChild("jaw");
		this.leg_fl = root.getChild("leg_fl");
		this.leg_fr = root.getChild("leg_fr");
		this.leg_bl = root.getChild("leg_bl");
		this.leg_br = root.getChild("leg_br");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-5.00F, -2.00F, -5.00F, 10.00F, 5.00F, 10.00F, new Dilation(0.00F))
			.uv(0, 15).cuboid(-6.50F, -5.50F, -6.50F, 13.00F, 3.50F, 13.00F, new Dilation(0.00F))
			.uv(0, 31).cuboid(-4.00F, -7.50F, -4.00F, 8.00F, 2.00F, 8.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 18.00F, 0.00F));
		ModelPartData jaw = modelPartData.addChild("jaw", ModelPartBuilder.create()
			.uv(32, 31).cuboid(-4.00F, 0.00F, -4.00F, 8.00F, 3.00F, 4.00F, new Dilation(0.00F))
			.uv(0, 41).cuboid(-3.00F, -1.00F, -3.80F, 6.00F, 1.50F, 1.30F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 18.00F, -4.00F));
		ModelPartData leg_fl = modelPartData.addChild("leg_fl", ModelPartBuilder.create()
			.uv(14, 41).cuboid(-1.50F, 0.00F, -1.50F, 3.00F, 4.00F, 3.00F, new Dilation(0.00F)), ModelTransform.pivot(-4.00F, 20.00F, -3.00F));
		ModelPartData leg_fr = modelPartData.addChild("leg_fr", ModelPartBuilder.create()
			.uv(26, 41).cuboid(-1.50F, 0.00F, -1.50F, 3.00F, 4.00F, 3.00F, new Dilation(0.00F)), ModelTransform.pivot(4.00F, 20.00F, -3.00F));
		ModelPartData leg_bl = modelPartData.addChild("leg_bl", ModelPartBuilder.create()
			.uv(38, 41).cuboid(-1.50F, 0.00F, -1.50F, 3.00F, 4.00F, 3.00F, new Dilation(0.00F)), ModelTransform.pivot(-4.00F, 20.00F, 3.00F));
		ModelPartData leg_br = modelPartData.addChild("leg_br", ModelPartBuilder.create()
			.uv(50, 41).cuboid(-1.50F, 0.00F, -1.50F, 3.00F, 4.00F, 3.00F, new Dilation(0.00F)), ModelTransform.pivot(4.00F, 20.00F, 3.00F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(SporeLurkerEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.jaw.pitch = 0.15F + MathHelper.sin(ageInTicks * 0.2F) * 0.18F + (this.handSwingProgress > 0 ? MathHelper.sin(this.handSwingProgress * (float) Math.PI) * 0.7F : 0.0F);
		this.leg_fl.pitch = MathHelper.cos(limbSwing * 0.8F) * 0.9F * limbSwingAmount;
		this.leg_br.pitch = MathHelper.cos(limbSwing * 0.8F) * 0.9F * limbSwingAmount;
		this.leg_fr.pitch = MathHelper.cos(limbSwing * 0.8F + (float) Math.PI) * 0.9F * limbSwingAmount;
		this.leg_bl.pitch = MathHelper.cos(limbSwing * 0.8F + (float) Math.PI) * 0.9F * limbSwingAmount;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		jaw.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_fl.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_fr.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_bl.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_br.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
