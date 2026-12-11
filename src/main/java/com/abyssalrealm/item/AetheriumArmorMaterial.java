package com.abyssalrealm.item;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class AetheriumArmorMaterial implements ArmorMaterial {
    public static final AetheriumArmorMaterial INSTANCE = new AetheriumArmorMaterial();

    private static final int[] BASE_DURABILITY = new int[] { 13, 15, 16, 11 };
    private static final int[] PROTECTION_VALUES = new int[] { 4, 8, 10, 4 }; // Boots, Leggings, Chestplate, Helmet

    @Override
    public int getDurability(ArmorItem.Type type) {
        return BASE_DURABILITY[type.getEquipmentSlot().getEntitySlotId()] * 45;
    }

    @Override
    public int getProtection(ArmorItem.Type type) {
        return PROTECTION_VALUES[type.getEquipmentSlot().getEntitySlotId()];
    }

    @Override
    public int getEnchantability() {
        return 20;
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.ofItems(ModItems.AETHERIUM_INGOT);
    }

    @Override
    public String getName() {
        return "aetherium";
    }

    @Override
    public float getToughness() {
        return 4.5F;
    }

    @Override
    public float getKnockbackResistance() {
        return 0.25F;
    }
}
