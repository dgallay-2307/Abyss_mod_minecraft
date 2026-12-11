package com.abyssalrealm.item;

import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;

public class AetheriumToolMaterial implements ToolMaterial {
    public static final AetheriumToolMaterial INSTANCE = new AetheriumToolMaterial();

    @Override
    public int getDurability() {
        return 3500;
    }

    @Override
    public float getMiningSpeedMultiplier() {
        return 12.0F;
    }

    @Override
    public float getAttackDamage() {
        return 5.5F;
    }

    @Override
    public int getMiningLevel() {
        return 5;
    }

    @Override
    public int getEnchantability() {
        return 22;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.ofItems(ModItems.AETHERIUM_INGOT);
    }
}
