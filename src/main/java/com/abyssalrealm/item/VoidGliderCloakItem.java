package com.abyssalrealm.item;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class VoidGliderCloakItem extends ArmorItem {
    public VoidGliderCloakItem(Settings settings) {
        super(SpecialArmorMaterials.VOID_GLIDER, Type.CHESTPLATE, settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);
        if (entity instanceof PlayerEntity player && player.getEquippedStack(EquipmentSlot.CHEST) == stack) {
            if (!player.isOnGround() && !player.getAbilities().flying && !player.isTouchingWater()
                    && player.isSneaking() && player.getVelocity().y < -0.10) {
                Vec3d look = player.getRotationVec(1.0F);
                Vec3d horizLook = new Vec3d(look.x, 0.0, look.z);
                if (horizLook.lengthSquared() > 1e-4) {
                    horizLook = horizLook.normalize().multiply(0.46);
                }
                Vec3d current = player.getVelocity();
                double nx = current.x * 0.6 + horizLook.x * 0.4;
                double nz = current.z * 0.6 + horizLook.z * 0.4;
                double ny = Math.max(current.y, -0.14);
                player.setVelocity(nx, ny, nz);
                player.fallDistance = 0.0F;

                if (world.isClient() && world.getTime() % 2 == 0) {
                    world.addParticle(ParticleTypes.PORTAL,
                            player.getX() + (world.random.nextDouble() - 0.5) * 0.8,
                            player.getY() + 0.6,
                            player.getZ() + (world.random.nextDouble() - 0.5) * 0.8,
                            0.0, -0.05, 0.0);
                }
            }
        }
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("Maintenir Sneak en l'air : Plane dans les cavernes").formatted(Formatting.LIGHT_PURPLE));
        tooltip.add(Text.literal("Annule les dégâts de chute pendant le vol plané").formatted(Formatting.AQUA));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
