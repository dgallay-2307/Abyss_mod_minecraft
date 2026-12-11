package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.ObsidianHoundEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class ObsidianHoundModel extends EntityModel<ObsidianHoundEntity> {
	private final ModelPart body;
	private final ModelPart tail;
	private final ModelPart head;
	private final ModelPart leg_fl;
	private final ModelPart leg_fr;
	private final ModelPart leg_bl;
	private final ModelPart leg_br;
	public ObsidianHoundModel(ModelPart root) {
		this.body = root.getChild("body");
		this.tail = root.getChild("tail");
		this.head = root.getChild("head");
		this.leg_fl = root.getChild("leg_fl");
		this.leg_fr = root.getChild("leg_fr");
		this.leg_bl = root.getChild("leg_bl");
		this.leg_br = root.getChild("leg_br");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-3.50F, -4.00F, -6.00F, 7.00F, 6.00F, 7.00F, new Dilation(0.00F))
			.uv(28, 0).cuboid(-3.00F, -3.50F, 1.00F, 6.00F, 5.00F, 6.00F, new Dilation(0.00F))
			.uv(52, 0).cuboid(-1.00F, -6.50F, -4.00F, 2.00F, 2.50F, 3.00F, new Dilation(0.00F))
			.uv(0, 13).cuboid(-1.00F, -6.00F, 1.00F, 2.00F, 2.50F, 3.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 15.00F, 0.00F));
		ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create(), ModelTransform.pivot(0.00F, 13.00F, 7.00F));
		tail.addChild("tail_seg_r0", ModelPartBuilder.create().uv(10, 13).cuboid(-1.00F, -1.00F, 0.00F, 2.00F, 2.00F, 6.00F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, 0.3491F, -0.0000F, 0.0000F));
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create()
			.uv(26, 13).cuboid(-3.00F, -3.00F, -5.00F, 6.00F, 5.50F, 5.00F, new Dilation(0.00F))
			.uv(48, 13).cuboid(-2.00F, -0.50F, -8.50F, 4.00F, 3.00F, 3.50F, new Dilation(0.00F))
			.uv(0, 23).cuboid(-1.80F, 2.40F, -8.20F, 3.60F, 1.40F, 1.20F, new Dilation(0.00F))
			.uv(8, 23).cuboid(-3.00F, -6.00F, -2.00F, 1.50F, 3.00F, 1.50F, new Dilation(0.00F))
			.uv(12, 23).cuboid(1.50F, -6.00F, -2.00F, 1.50F, 3.00F, 1.50F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 13.00F, -6.00F));
		ModelPartData leg_fl = modelPartData.addChild("leg_fl", ModelPartBuilder.create()
			.uv(16, 23).cuboid(-1.20F, 0.00F, -1.20F, 2.40F, 8.00F, 2.40F, new Dilation(0.00F)), ModelTransform.pivot(-2.50F, 16.00F, -4.50F));
		ModelPartData leg_fr = modelPartData.addChild("leg_fr", ModelPartBuilder.create()
			.uv(24, 23).cuboid(-1.20F, 0.00F, -1.20F, 2.40F, 8.00F, 2.40F, new Dilation(0.00F)), ModelTransform.pivot(2.50F, 16.00F, -4.50F));
		ModelPartData leg_bl = modelPartData.addChild("leg_bl", ModelPartBuilder.create()
			.uv(32, 23).cuboid(-1.20F, 0.00F, -1.20F, 2.40F, 8.00F, 2.40F, new Dilation(0.00F)), ModelTransform.pivot(-2.50F, 16.00F, 5.50F));
		ModelPartData leg_br = modelPartData.addChild("leg_br", ModelPartBuilder.create()
			.uv(40, 23).cuboid(-1.20F, 0.00F, -1.20F, 2.40F, 8.00F, 2.40F, new Dilation(0.00F)), ModelTransform.pivot(2.50F, 16.00F, 5.50F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(ObsidianHoundEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F) * 0.7F;
		this.head.pitch = headPitch * ((float) Math.PI / 180.0F) * 0.7F;
		this.leg_fl.pitch = MathHelper.cos(limbSwing * 0.85F) * 1.2F * limbSwingAmount;
		this.leg_br.pitch = MathHelper.cos(limbSwing * 0.85F) * 1.2F * limbSwingAmount;
		this.leg_fr.pitch = MathHelper.cos(limbSwing * 0.85F + (float) Math.PI) * 1.2F * limbSwingAmount;
		this.leg_bl.pitch = MathHelper.cos(limbSwing * 0.85F + (float) Math.PI) * 1.2F * limbSwingAmount;
		this.tail.yaw = MathHelper.sin(ageInTicks * 0.25F) * 0.35F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tail.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_fl.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_fr.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_bl.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		leg_br.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
