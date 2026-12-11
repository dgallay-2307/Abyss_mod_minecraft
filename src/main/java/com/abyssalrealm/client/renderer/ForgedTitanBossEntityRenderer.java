package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.client.model.ForgedTitanModel;
import com.abyssalrealm.client.model.ModModelLayers;
import com.abyssalrealm.entity.boss.ForgedTitanBossEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class ForgedTitanBossEntityRenderer extends MobEntityRenderer<ForgedTitanBossEntity, ForgedTitanModel> {
    private static final Identifier TEXTURE = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/forged_titan.png");

    public ForgedTitanBossEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new ForgedTitanModel(context.getPart(ModModelLayers.FORGED_TITAN)), 1.5F);
    }

    @Override
    protected void scale(ForgedTitanBossEntity entity, MatrixStack matrices, float amount) {
        matrices.scale(1.22F, 1.22F, 1.22F);
        super.scale(entity, matrices, amount);
    }

    @Override
    public Identifier getTexture(ForgedTitanBossEntity entity) {
        return TEXTURE;
    }
}
