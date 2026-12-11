package com.abyssalrealm.item;

import com.abyssalrealm.entity.attack.CrystalSpikeEntity;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.block.BlockState;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class TitanForgehammerItem extends PickaxeItem {
    private static boolean miningArea = false;

    public TitanForgehammerItem(Settings settings) {
        super(TitanToolMaterial.INSTANCE, 4, -2.9F, settings);
    }

    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }

    public static void registerHammerEvents() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            if (world.isClient() || miningArea || player.isSneaking()) {
                return;
            }
            ItemStack mainHand = player.getMainHandStack();
            if (!mainHand.isOf(ModItems.TITAN_FORGEHAMMER)) {
                return;
            }
            if (!(player instanceof ServerPlayerEntity serverPlayer)) {
                return;
            }
            if (!mainHand.isSuitableFor(state)) {
                return;
            }

            // Determine hit face from player look direction
            HitResult hit = player.raycast(6.0, 0.0F, false);
            Direction face = (hit instanceof BlockHitResult bhr) ? bhr.getSide() : player.getHorizontalFacing();

            miningArea = true;
            try {
                for (int a = -1; a <= 1; a++) {
                    for (int b = -1; b <= 1; b++) {
                        if (a == 0 && b == 0) continue;
                        BlockPos targetPos;
                        if (face.getAxis() == Direction.Axis.Y) {
                            targetPos = pos.add(a, 0, b);
                        } else if (face.getAxis() == Direction.Axis.X) {
                            targetPos = pos.add(0, a, b);
                        } else {
                            targetPos = pos.add(a, b, 0);
                        }
                        BlockState targetState = world.getBlockState(targetPos);
                        if (!targetState.isAir()
                                && targetState.getHardness(world, targetPos) >= 0.0F
                                && mainHand.isSuitableFor(targetState)) {
                            serverPlayer.interactionManager.tryBreakBlock(targetPos);
                        }
                    }
                }
            } finally {
                miningArea = false;
            }
        });
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient()) {
            Vec3d look = user.getRotationVec(1.0F);
            Vec3d horiz = new Vec3d(look.x, 0.0, look.z);
            if (horiz.lengthSquared() < 1e-4) {
                horiz = Vec3d.fromPolar(0.0F, user.getYaw());
            }
            horiz = horiz.normalize();
            float yaw = (float) (MathHelper.atan2(horiz.z, horiz.x) * (180.0 / Math.PI)) - 90.0F;

            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.BLOCK_AMETHYST_CLUSTER_BREAK, SoundCategory.PLAYERS, 1.4F, 0.7F);
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ENTITY_IRON_GOLEM_ATTACK, SoundCategory.PLAYERS, 1.0F, 0.65F);

            for (int i = 1; i <= 8; i++) {
                double sx = user.getX() + horiz.x * (i * 1.45);
                double sz = user.getZ() + horiz.z * (i * 1.45);
                double sy = user.getY();
                // Snap spike to ground if nearby
                BlockPos base = BlockPos.ofFloored(sx, sy, sz);
                for (int dy = 2; dy >= -3; dy--) {
                    BlockPos check = base.add(0, dy, 0);
                    if (!world.getBlockState(check.down()).isAir() && world.getBlockState(check).isAir()) {
                        sy = check.getY();
                        break;
                    }
                }
                CrystalSpikeEntity spike = new CrystalSpikeEntity(world, sx, sy, sz, yaw, i * 2, user);
                world.spawnEntity(spike);
            }

            stack.damage(3, user, p -> p.sendToolBreakStatus(hand));
        }

        user.getItemCooldownManager().set(this, 80); // 4s cooldown
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("Minage en zone 3×3 (Sneak pour miner 1×1)").formatted(Formatting.AQUA));
        tooltip.add(Text.literal("Clic-Droit : Fait jaillir une ligne de Pics de Cristal 3D").formatted(Formatting.LIGHT_PURPLE));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
