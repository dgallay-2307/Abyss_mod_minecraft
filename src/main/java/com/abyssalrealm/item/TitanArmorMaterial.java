package com.abyssalrealm.item;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class TitanArmorMaterial implements ArmorMaterial {
    public static final TitanArmorMaterial INSTANCE = new TitanArmorMaterial();

    private static final int[] BASE_DURABILITY = new int[] { 13, 15, 16, 11 };
    private static final int[] PROTECTION_VALUES = new int[] { 5, 9, 11, 5 }; // Boots, Leggings, Chestplate, Helmet

    @Override
    public int getDurability(ArmorItem.Type type) {
        return BASE_DURABILITY[type.getEquipmentSlot().getEntitySlotId()] * 60;
    }

    @Override
    public int getProtection(ArmorItem.Type type) {
        return PROTECTION_VALUES[type.getEquipmentSlot().getEntitySlotId()];
    }

    @Override
    public int getEnchantability() {
        return 24;
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.ofItems(ModItems.TITAN_FORGED_PLATING);
    }

    @Override
    public String getName() {
        return "titan";
    }

    @Override
    public float getToughness() {
        return 6.0F;
    }

    @Override
    public float getKnockbackResistance() {
        return 0.40F;
    }
}
