package com.abyssalrealm.client.renderer;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.ProjectileEntityRenderer;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.util.Identifier;

public class AbyssalArrowEntityRenderer<T extends PersistentProjectileEntity> extends ProjectileEntityRenderer<T> {
    private static final Identifier TEXTURE = new Identifier("textures/entity/projectiles/arrow.png");

    public AbyssalArrowEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(T entity) {
        return TEXTURE;
    }
}
