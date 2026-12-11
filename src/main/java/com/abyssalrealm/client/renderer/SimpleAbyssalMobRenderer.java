package com.abyssalrealm.client.renderer;

import com.abyssalrealm.AbyssalRealm;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

public class SimpleAbyssalMobRenderer<T extends MobEntity, M extends EntityModel<T>> extends MobEntityRenderer<T, M> {
    private final Identifier texture;
    private final boolean translucent;
    private final float scale;

    public SimpleAbyssalMobRenderer(EntityRendererFactory.Context context, EntityModelLayer layer,
                                    Function<ModelPart, M> modelFactory, String textureName,
                                    float shadowRadius, boolean translucent, float scale) {
        super(context, modelFactory.apply(context.getPart(layer)), shadowRadius);
        this.texture = new Identifier(AbyssalRealm.MOD_ID, "textures/entity/" + textureName + ".png");
        this.translucent = translucent;
        this.scale = scale;
    }

    @Override
    protected void scale(T entity, MatrixStack matrices, float amount) {
        if (this.scale != 1.0F) {
            matrices.scale(this.scale, this.scale, this.scale);
        }
        super.scale(entity, matrices, amount);
    }

    @Nullable
    @Override
    protected RenderLayer getRenderLayer(T entity, boolean showBody, boolean translucent, boolean showOutline) {
        if (showBody && this.translucent) {
            return RenderLayer.getEntityTranslucent(this.texture);
        }
        return super.getRenderLayer(entity, showBody, translucent, showOutline);
    }

    @Override
    public Identifier getTexture(T entity) {
        return this.texture;
    }
}
