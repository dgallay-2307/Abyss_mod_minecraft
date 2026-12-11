package com.abyssalrealm.item;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class VoidMembraneItem extends Item {
    public VoidMembraneItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        ItemStack chest = user.getEquippedStack(EquipmentSlot.CHEST);
        ItemStack other = user.getStackInHand(hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND);
        ItemStack targetElytra = chest.isOf(Items.ELYTRA) && chest.isDamaged()
                ? chest
                : (other.isOf(Items.ELYTRA) && other.isDamaged() ? other : ItemStack.EMPTY);

        if (targetElytra.isEmpty()) {
            return TypedActionResult.pass(stack);
        }

        if (!world.isClient()) {
            targetElytra.setDamage(Math.max(0, targetElytra.getDamage() - 150));
            if (!user.getAbilities().creativeMode) {
                stack.decrement(1);
            }
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.BLOCK_ANVIL_USE, SoundCategory.PLAYERS, 0.7F, 1.4F);
            user.sendMessage(Text.literal("✦ Élytres réparées (+150 durabilité) !").formatted(Formatting.LIGHT_PURPLE), true);
        }
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("Clic-Droit avec des Élytres endommagées : Répare +150 durabilité").formatted(Formatting.LIGHT_PURPLE));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
