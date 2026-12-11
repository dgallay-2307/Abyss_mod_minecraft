package com.abyssalrealm.item;

import com.abyssalrealm.entity.CrystalShardEntity;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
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

public class CrystalStaffItem extends Item {
    public CrystalStaffItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient()) {
            float[] yawOffsets = new float[]{-6.0F, 0.0F, 6.0F};
            for (float offset : yawOffsets) {
                CrystalShardEntity shard = new CrystalShardEntity(world, user);
                shard.setVelocity(user, user.getPitch(), user.getYaw() + offset, 0.0F, 1.9F, 1.2F);
                world.spawnEntity(shard);
            }
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.PLAYERS, 1.2F, 1.3F);
            stack.damage(1, user, p -> p.sendToolBreakStatus(hand));
        }

        user.getItemCooldownManager().set(this, 30); // 1.5s cooldown
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("Clic-Droit : Rafale de 3 Éclats de Cristal 3D").formatted(Formatting.LIGHT_PURPLE));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
