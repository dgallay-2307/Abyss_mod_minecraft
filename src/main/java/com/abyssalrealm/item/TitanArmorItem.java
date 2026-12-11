package com.abyssalrealm.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public class TitanArmorItem extends ArmorItem {
    private static final UUID[] HEALTH_MODIFIER_UUIDS = new UUID[]{
            UUID.fromString("3e7a6d10-1b2c-4f88-9001-111111111111"), // FEET
            UUID.fromString("3e7a6d10-1b2c-4f88-9002-222222222222"), // LEGS
            UUID.fromString("3e7a6d10-1b2c-4f88-9003-333333333333"), // CHEST
            UUID.fromString("3e7a6d10-1b2c-4f88-9004-444444444444")  // HEAD
    };

    private final Multimap<EntityAttribute, EntityAttributeModifier> customModifiers;

    public TitanArmorItem(Type type, Settings settings) {
        super(TitanArmorMaterial.INSTANCE, type, settings);
        ImmutableMultimap.Builder<EntityAttribute, EntityAttributeModifier> builder = ImmutableMultimap.builder();
        builder.putAll(super.getAttributeModifiers(type.getEquipmentSlot()));
        int idx = type.getEquipmentSlot().getEntitySlotId();
        builder.put(EntityAttributes.GENERIC_MAX_HEALTH, new EntityAttributeModifier(
                HEALTH_MODIFIER_UUIDS[idx],
                "Titan forged vitality",
                2.0, // +1 heart per piece (+4 full hearts for complete set!)
                EntityAttributeModifier.Operation.ADDITION
        ));
        this.customModifiers = builder.build();
    }

    @Override
    public Multimap<EntityAttribute, EntityAttributeModifier> getAttributeModifiers(EquipmentSlot slot) {
        return slot == this.type.getEquipmentSlot() ? this.customModifiers : super.getAttributeModifiers(slot);
    }

    public static boolean hasFullTitanSet(PlayerEntity player) {
        return player.getEquippedStack(EquipmentSlot.HEAD).isOf(ModItems.TITAN_HELMET)
                && player.getEquippedStack(EquipmentSlot.CHEST).isOf(ModItems.TITAN_CHESTPLATE)
                && player.getEquippedStack(EquipmentSlot.LEGS).isOf(ModItems.TITAN_LEGGINGS)
                && player.getEquippedStack(EquipmentSlot.FEET).isOf(ModItems.TITAN_BOOTS);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);
        if (!world.isClient() && this.type == Type.CHESTPLATE && entity instanceof PlayerEntity player) {
            if (player.getEquippedStack(EquipmentSlot.CHEST) == stack && hasFullTitanSet(player)) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 80, 0, false, false, true));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 80, 0, false, false, true));
                if (player.isOnFire()) {
                    player.extinguish();
                }
            }
        }
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("+1 Cœur par pièce (+4 cœurs en set complet)").formatted(Formatting.LIGHT_PURPLE));
        tooltip.add(Text.literal("Set complet : Immunité Feu/Lave/Magma & Résistance I").formatted(Formatting.AQUA));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
