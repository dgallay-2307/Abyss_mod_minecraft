package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.client.model.VoidArchonModel;
import com.abyssalrealm.entity.boss.VoidArchonBossEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class VoidArchonBossEntityRenderer extends MobEntityRenderer<VoidArchonBossEntity, VoidArchonModel> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/void_archon.png");

    public VoidArchonBossEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new VoidArchonModel(context.getPart(ModModelLayers.VOID_ARCHON)), 1.2F);
    }

    @Override
    protected void scale(VoidArchonBossEntity entity, MatrixStack matrices, float amount) {
        matrices.scale(1.45F, 1.45F, 1.45F);
        super.scale(entity, matrices, amount);
    }

    @Override
    public Identifier getTexture(VoidArchonBossEntity entity) {
        return TEXTURE;
    }
}
