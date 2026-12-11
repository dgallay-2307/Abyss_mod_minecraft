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
public class CrystalShardModel<T extends Entity> extends EntityModel<T> {
	private final ModelPart shard;
	public CrystalShardModel(ModelPart root) {
		this.shard = root.getChild("shard");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData shard = modelPartData.addChild("shard", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5F, -1.5F, -5.0F, 3.0F, 3.0F, 9.0F, new Dilation(0.0F))
		.uv(24, 0).cuboid(-1.0F, -1.0F, -9.0F, 2.0F, 2.0F, 4.0F, new Dilation(0.0F))
		.uv(36, 0).cuboid(-1.0F, -1.0F, 4.0F, 2.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));

		ModelPartData fin_r_r1 = shard.addChild("fin_r_r1", ModelPartBuilder.create().uv(96, 0).cuboid(0.0F, -0.5F, -3.0F, 2.5F, 1.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(1.5F, 0.0F, 1.0F, 0.0F, 0.3142F, 0.0F));

		ModelPartData fin_l_r1 = shard.addChild("fin_l_r1", ModelPartBuilder.create().uv(78, 0).cuboid(-2.5F, -0.5F, -3.0F, 2.5F, 1.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, 0.0F, 1.0F, 0.0F, -0.3142F, 0.0F));

		ModelPartData fin_bot_r1 = shard.addChild("fin_bot_r1", ModelPartBuilder.create().uv(62, 0).cuboid(-0.5F, 0.0F, -3.0F, 1.0F, 2.5F, 7.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 1.0F, -0.3142F, 0.0F, 0.0F));

		ModelPartData fin_top_r1 = shard.addChild("fin_top_r1", ModelPartBuilder.create().uv(46, 0).cuboid(-0.5F, -2.5F, -3.0F, 1.0F, 2.5F, 7.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -1.0F, 1.0F, 0.3142F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}
	@Override
	public void setAngles(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.shard.roll = ageInTicks * 0.45F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		shard.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}