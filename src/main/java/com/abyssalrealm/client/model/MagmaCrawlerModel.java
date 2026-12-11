package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.MagmaCrawlerEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class MagmaCrawlerModel extends EntityModel<MagmaCrawlerEntity> {
	private final ModelPart head;
	private final ModelPart seg_0;
	private final ModelPart seg_1;
	private final ModelPart seg_2;
	private final ModelPart seg_3;
	public MagmaCrawlerModel(ModelPart root) {
		this.head = root.getChild("head");
		this.seg_0 = root.getChild("seg_0");
		this.seg_1 = root.getChild("seg_1");
		this.seg_2 = root.getChild("seg_2");
		this.seg_3 = root.getChild("seg_3");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create()
			.uv(0, 0).cuboid(-4.00F, -3.00F, -5.00F, 8.00F, 6.00F, 6.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 19.00F, -7.00F));
		head.addChild("mandible_l_r0", ModelPartBuilder.create().uv(28, 0).cuboid(-1.00F, -1.50F, -3.00F, 1.50F, 2.50F, 3.50F, new Dilation(0.00F)), ModelTransform.of(-3.00F, 2.00F, -5.00F, -0.0000F, 0.3142F, 0.0000F));
		head.addChild("mandible_r_r1", ModelPartBuilder.create().uv(36, 0).cuboid(-0.50F, -1.50F, -3.00F, 1.50F, 2.50F, 3.50F, new Dilation(0.00F)), ModelTransform.of(3.00F, 2.00F, -5.00F, -0.0000F, -0.3142F, 0.0000F));
		ModelPartData seg_0 = modelPartData.addChild("seg_0", ModelPartBuilder.create()
			.uv(44, 0).cuboid(-4.50F, -3.00F, 0.00F, 9.00F, 5.50F, 4.50F, new Dilation(0.00F))
			.uv(70, 0).cuboid(-3.70F, -1.50F, 4.00F, 7.40F, 3.50F, 1.20F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 19.00F, -6.00F));
		seg_0.addChild("leg_l_0_r0", ModelPartBuilder.create().uv(86, 0).cuboid(-2.50F, -0.50F, -0.50F, 2.50F, 3.00F, 1.50F, new Dilation(0.00F)), ModelTransform.of(-4.50F, 2.50F, 2.00F, -0.0000F, -0.0000F, -0.4363F));
		seg_0.addChild("leg_r_0_r1", ModelPartBuilder.create().uv(92, 0).cuboid(0.00F, -0.50F, -0.50F, 2.50F, 3.00F, 1.50F, new Dilation(0.00F)), ModelTransform.of(4.50F, 2.50F, 2.00F, -0.0000F, -0.0000F, 0.4363F));
		ModelPartData seg_1 = modelPartData.addChild("seg_1", ModelPartBuilder.create()
			.uv(98, 0).cuboid(-4.20F, -2.60F, 0.00F, 8.40F, 5.10F, 4.50F, new Dilation(0.00F))
			.uv(0, 12).cuboid(-3.40F, -1.20F, 4.00F, 6.80F, 3.20F, 1.20F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 19.00F, -1.00F));
		seg_1.addChild("leg_l_1_r0", ModelPartBuilder.create().uv(14, 12).cuboid(-2.50F, -0.50F, -0.50F, 2.50F, 3.00F, 1.50F, new Dilation(0.00F)), ModelTransform.of(-4.20F, 2.50F, 2.00F, -0.0000F, -0.0000F, -0.4363F));
		seg_1.addChild("leg_r_1_r1", ModelPartBuilder.create().uv(20, 12).cuboid(0.00F, -0.50F, -0.50F, 2.50F, 3.00F, 1.50F, new Dilation(0.00F)), ModelTransform.of(4.20F, 2.50F, 2.00F, -0.0000F, -0.0000F, 0.4363F));
		ModelPartData seg_2 = modelPartData.addChild("seg_2", ModelPartBuilder.create()
			.uv(26, 12).cuboid(-3.80F, -2.20F, 0.00F, 7.60F, 4.70F, 4.50F, new Dilation(0.00F))
			.uv(48, 12).cuboid(-3.00F, -0.90F, 4.00F, 6.00F, 2.90F, 1.20F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 19.00F, 4.00F));
		seg_2.addChild("leg_l_2_r0", ModelPartBuilder.create().uv(62, 12).cuboid(-2.50F, -0.50F, -0.50F, 2.50F, 3.00F, 1.50F, new Dilation(0.00F)), ModelTransform.of(-3.80F, 2.50F, 2.00F, -0.0000F, -0.0000F, -0.4363F));
		seg_2.addChild("leg_r_2_r1", ModelPartBuilder.create().uv(68, 12).cuboid(0.00F, -0.50F, -0.50F, 2.50F, 3.00F, 1.50F, new Dilation(0.00F)), ModelTransform.of(3.80F, 2.50F, 2.00F, -0.0000F, -0.0000F, 0.4363F));
		ModelPartData seg_3 = modelPartData.addChild("seg_3", ModelPartBuilder.create()
			.uv(74, 12).cuboid(-3.20F, -1.80F, 0.00F, 6.40F, 4.30F, 4.50F, new Dilation(0.00F))
			.uv(94, 12).cuboid(-2.40F, -0.60F, 4.00F, 4.80F, 2.60F, 1.20F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 19.00F, 9.00F));
		seg_3.addChild("leg_l_3_r0", ModelPartBuilder.create().uv(104, 12).cuboid(-2.50F, -0.50F, -0.50F, 2.50F, 3.00F, 1.50F, new Dilation(0.00F)), ModelTransform.of(-3.20F, 2.50F, 2.00F, -0.0000F, -0.0000F, -0.4363F));
		seg_3.addChild("leg_r_3_r1", ModelPartBuilder.create().uv(110, 12).cuboid(0.00F, -0.50F, -0.50F, 2.50F, 3.00F, 1.50F, new Dilation(0.00F)), ModelTransform.of(3.20F, 2.50F, 2.00F, -0.0000F, -0.0000F, 0.4363F));
		return TexturedModelData.of(modelData, 128, 64);
	}
	@Override
	public void setAngles(MagmaCrawlerEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.head.yaw = netHeadYaw * ((float) Math.PI / 180.0F) * 0.6F;
		float w = ageInTicks * 0.35F + limbSwing * 0.6F;
		this.seg_0.yaw = MathHelper.sin(w) * 0.16F;
		this.seg_1.yaw = MathHelper.sin(w - 0.9F) * 0.24F;
		this.seg_2.yaw = MathHelper.sin(w - 1.8F) * 0.32F;
		this.seg_3.yaw = MathHelper.sin(w - 2.7F) * 0.40F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		seg_0.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		seg_1.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		seg_2.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		seg_3.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
