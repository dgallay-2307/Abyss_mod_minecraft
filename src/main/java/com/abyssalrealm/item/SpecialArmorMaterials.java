package com.abyssalrealm.item;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

import java.util.function.Supplier;

public enum SpecialArmorMaterials implements ArmorMaterial {
    ARCHON_CROWN("archon_crown", 50, new int[]{3, 6, 8, 5}, 25, SoundEvents.ITEM_ARMOR_EQUIP_GOLD, 4.5F, 0.15F,
            () -> Ingredient.ofItems(ModItems.ECLIPSE_ESSENCE)),
    VOID_GLIDER("void_glider", 40, new int[]{3, 5, 6, 3}, 18, SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA, 2.0F, 0.05F,
            () -> Ingredient.ofItems(ModItems.VOID_MEMBRANE)),
    ASH_BOOTS("ash", 42, new int[]{4, 6, 7, 3}, 16, SoundEvents.ITEM_ARMOR_EQUIP_LEATHER, 2.5F, 0.10F,
            () -> Ingredient.ofItems(ModItems.FIREPROOF_ASH_LEATHER));

    private static final int[] BASE_DURABILITY = new int[]{13, 15, 16, 11};
    private final String name;
    private final int durabilityMultiplier;
    private final int[] protectionAmounts;
    private final int enchantability;
    private final SoundEvent equipSound;
    private final float toughness;
    private final float knockbackResistance;
    private final Supplier<Ingredient> repairIngredient;

    SpecialArmorMaterials(String name, int durabilityMultiplier, int[] protectionAmounts, int enchantability,
                          SoundEvent equipSound, float toughness, float knockbackResistance,
                          Supplier<Ingredient> repairIngredient) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.protectionAmounts = protectionAmounts;
        this.enchantability = enchantability;
        this.equipSound = equipSound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getDurability(ArmorItem.Type type) {
        return BASE_DURABILITY[type.getEquipmentSlot().getEntitySlotId()] * durabilityMultiplier;
    }

    @Override
    public int getProtection(ArmorItem.Type type) {
        return protectionAmounts[type.getEquipmentSlot().getEntitySlotId()];
    }

    @Override
    public int getEnchantability() {
        return enchantability;
    }

    @Override
    public SoundEvent getEquipSound() {
        return equipSound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient.get();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public float getToughness() {
        return toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return knockbackResistance;
    }
}
