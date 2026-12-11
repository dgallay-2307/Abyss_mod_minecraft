package com.abyssalrealm.block;

import com.abyssalrealm.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class AbyssalCoreBlock extends Block {
    public AbyssalCoreBlock(Settings settings) {
        super(settings);
    }

    public static boolean isAbyssalRepairable(ItemStack stack) {
        if (stack.isEmpty() || !stack.isDamageable()) {
            return false;
        }
        Item item = stack.getItem();
        return item == ModItems.VOID_BLADE
                || item == ModItems.AETHERIUM_SWORD
                || item == ModItems.AETHERIUM_PICKAXE
                || item == ModItems.AETHERIUM_AXE
                || item == ModItems.AETHERIUM_SHOVEL
                || item == ModItems.AETHERIUM_HOE
                || item == ModItems.AETHERIUM_HELMET
                || item == ModItems.AETHERIUM_CHESTPLATE
                || item == ModItems.AETHERIUM_LEGGINGS
                || item == ModItems.AETHERIUM_BOOTS
                || item == ModItems.TITAN_FORGEHAMMER
                || item == ModItems.TITAN_HELMET
                || item == ModItems.TITAN_CHESTPLATE
                || item == ModItems.TITAN_LEGGINGS
                || item == ModItems.TITAN_BOOTS
                || item == ModItems.ARCHON_CROWN
                || item == ModItems.CRYSTAL_SHIELD
                || item == ModItems.CRYSTAL_STAFF
                || item == ModItems.OBSIDIAN_DAGGERS
                || item == ModItems.CANOPY_GRAPPLING_HOOK
                || item == ModItems.VOID_GLIDER_CLOAK
                || item == ModItems.ASH_BOOTS;
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        ItemStack stack = player.getStackInHand(hand);
        if (!isAbyssalRepairable(stack)) {
            return ActionResult.PASS;
        }

        if (!world.isClient()) {
            if (!stack.isDamaged()) {
                player.sendMessage(
                        Text.literal("Cet équipement abyssal est déjà intact.").formatted(Formatting.GRAY),
                        true
                );
                return ActionResult.SUCCESS;
            }

            stack.setDamage(0);
            world.playSound(null, pos, SoundEvents.BLOCK_ANVIL_USE, SoundCategory.BLOCKS, 0.85F, 1.35F);
            world.playSound(null, pos, SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.BLOCKS, 1.3F, 1.1F);

            if (world instanceof ServerWorld serverWorld) {
                double cx = pos.getX() + 0.5;
                double cy = pos.getY() + 1.05;
                double cz = pos.getZ() + 0.5;
                serverWorld.spawnParticles(ParticleTypes.ENCHANT, cx, cy, cz, 32, 0.5, 0.4, 0.5, 0.35);
                serverWorld.spawnParticles(ParticleTypes.END_ROD, cx, cy, cz, 18, 0.4, 0.35, 0.4, 0.08);
                serverWorld.spawnParticles(ParticleTypes.DRAGON_BREATH, cx, cy, cz, 14, 0.35, 0.25, 0.35, 0.04);
            }

            player.sendMessage(
                    Text.literal("✦ ").formatted(Formatting.AQUA)
                            .append(stack.getName().copy().formatted(Formatting.LIGHT_PURPLE))
                            .append(Text.literal(" entièrement réparé !").formatted(Formatting.AQUA)),
                    true
            );
        }

        return ActionResult.success(world.isClient());
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        if (random.nextInt(3) == 0) {
            double x = pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.8;
            double y = pos.getY() + 0.6 + random.nextDouble() * 0.6;
            double z = pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.8;
            world.addParticle(ParticleTypes.GLOW, x, y, z, 0.0, 0.02, 0.0);
        }
        if (random.nextInt(6) == 0) {
            double x = pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.9;
            double y = pos.getY() + 1.05;
            double z = pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.9;
            world.addParticle(ParticleTypes.ENCHANT, x, y, z, 0.0, 0.05, 0.0);
        }
    }
}
