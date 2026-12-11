package com.abyssalrealm.item;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.ThrownEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.BiFunction;

public class SimpleThrownItem extends Item {
    private final BiFunction<World, PlayerEntity, ThrownEntity> factory;
    private final float speed;
    private final int cooldown;
    private final String desc;

    public SimpleThrownItem(Settings settings, BiFunction<World, PlayerEntity, ThrownEntity> factory,
                            float speed, int cooldown, String desc) {
        super(settings);
        this.factory = factory;
        this.speed = speed;
        this.cooldown = cooldown;
        this.desc = desc;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        world.playSound(null, user.getX(), user.getY(), user.getZ(),
                SoundEvents.ENTITY_ENDER_PEARL_THROW, SoundCategory.PLAYERS, 0.7F, 1.1F);

        if (!world.isClient()) {
            ThrownEntity proj = factory.apply(world, user);
            proj.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, speed, 1.0F);
            world.spawnEntity(proj);
            if (!user.getAbilities().creativeMode) {
                stack.decrement(1);
            }
        }
        if (cooldown > 0) {
            user.getItemCooldownManager().set(this, cooldown);
        }
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal(desc).formatted(Formatting.LIGHT_PURPLE));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
