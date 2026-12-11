package com.abyssalrealm.client.model;

import com.abyssalrealm.entity.PrismWispEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

// Generated for Blockbench (.bbmodel) & Fabric 1.20.1 (Yarn)
public class PrismWispModel extends EntityModel<PrismWispEntity> {
	private final ModelPart core;
	private final ModelPart orbit;
	public PrismWispModel(ModelPart root) {
		this.core = root.getChild("core");
		this.orbit = root.getChild("orbit");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData core = modelPartData.addChild("core", ModelPartBuilder.create(), ModelTransform.pivot(0.00F, 12.00F, 0.00F));
		core.addChild("octa_a_r0", ModelPartBuilder.create().uv(0, 0).cuboid(-3.00F, -3.00F, -3.00F, 6.00F, 6.00F, 6.00F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.0000F, -0.7854F, 0.0000F));
		core.addChild("octa_b_r1", ModelPartBuilder.create().uv(24, 0).cuboid(-2.50F, -2.50F, -2.50F, 5.00F, 5.00F, 5.00F, new Dilation(0.00F)), ModelTransform.of(0.00F, 0.00F, 0.00F, -0.7854F, -0.0000F, 0.0000F));
		ModelPartData orbit = modelPartData.addChild("orbit", ModelPartBuilder.create()
			.uv(0, 12).cuboid(-1.50F, -8.00F, -1.50F, 3.00F, 3.50F, 3.00F, new Dilation(0.00F)), ModelTransform.pivot(0.00F, 12.00F, 0.00F));
		orbit.addChild("prism_l_r0", ModelPartBuilder.create().uv(44, 0).cuboid(-1.50F, -4.00F, -1.50F, 2.50F, 7.00F, 3.00F, new Dilation(0.00F)), ModelTransform.of(-6.00F, 0.00F, 0.00F, -0.0000F, -0.0000F, -0.3142F));
		orbit.addChild("prism_r_r1", ModelPartBuilder.create().uv(54, 0).cuboid(-1.00F, -4.00F, -1.50F, 2.50F, 7.00F, 3.00F, new Dilation(0.00F)), ModelTransform.of(6.00F, 0.00F, 0.00F, -0.0000F, -0.0000F, 0.3142F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(PrismWispEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.core.yaw = ageInTicks * 0.08F;
		this.core.pivotY = 12.0F + MathHelper.sin(ageInTicks * 0.16F) * 1.6F;
		this.orbit.yaw = -ageInTicks * 0.18F;
		this.orbit.pivotY = 12.0F + MathHelper.sin(ageInTicks * 0.16F) * 1.6F;
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		core.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		orbit.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}
