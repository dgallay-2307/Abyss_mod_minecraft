package com.abyssalrealm.item;

import net.minecraft.block.Blocks;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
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

public class AshBootsItem extends ArmorItem {
    public AshBootsItem(Settings settings) {
        super(SpecialArmorMaterials.ASH_BOOTS, Type.BOOTS, settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);
        if (!world.isClient() && entity instanceof PlayerEntity player
                && player.getEquippedStack(EquipmentSlot.FEET) == stack) {
            if (world.getBlockState(player.getBlockPos().down()).isOf(Blocks.MAGMA_BLOCK)
                    || world.getBlockState(player.getBlockPos()).isOf(Blocks.FIRE)
                    || world.getBlockState(player.getBlockPos()).isOf(Blocks.SOUL_FIRE)
                    || player.isOnFire()) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 60, 0, false, false, true));
                player.extinguish();
            }
        }
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("Immunité au Magma Violet, Magma et flammes au sol").formatted(Formatting.GOLD));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
