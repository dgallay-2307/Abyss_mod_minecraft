package com.abyssalrealm.item;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SmokeCloakItem extends Item {
    public SmokeCloakItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient()) {
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 120, 0));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 120, 1));
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.BLOCK_FIRE_EXTINGUISH, SoundCategory.PLAYERS, 0.9F, 0.75F);
            if (world instanceof ServerWorld sw) {
                sw.spawnParticles(ParticleTypes.LARGE_SMOKE, user.getX(), user.getY() + 1.0, user.getZ(), 32, 0.6, 0.8, 0.6, 0.04);
                sw.spawnParticles(ParticleTypes.ASH, user.getX(), user.getY() + 1.0, user.getZ(), 24, 0.7, 0.9, 0.7, 0.05);
            }
            stack.damage(1, user, p -> p.sendToolBreakStatus(hand));
        }
        user.getItemCooldownManager().set(this, 280); // 14s cooldown
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("Clic-Droit : Invisibilité + Vitesse II pendant 6s").formatted(Formatting.GRAY));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
