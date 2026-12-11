package com.abyssalrealm.item;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CrystalShieldItem extends ShieldItem {
    public CrystalShieldItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean canRepair(ItemStack stack, ItemStack ingredient) {
        return ingredient.isOf(ModItems.CRYSTAL_CARAPACE) || super.canRepair(stack, ingredient);
    }

    public static void registerShieldEvents() {
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (entity instanceof PlayerEntity player && player.isBlocking()) {
                ItemStack active = player.getActiveItem();
                if (active.isOf(ModItems.CRYSTAL_SHIELD) && amount > 0.0F) {
                    Entity attacker = source.getAttacker();
                    if (attacker instanceof LivingEntity livingAttacker && livingAttacker != player) {
                        Vec3d toAttacker = livingAttacker.getPos().subtract(player.getPos()).normalize();
                        Vec3d look = player.getRotationVec(1.0F).normalize();
                        if (toAttacker.dotProduct(look) > 0.0) {
                            livingAttacker.damage(player.getWorld().getDamageSources().thorns(player), 5.0F);
                            livingAttacker.takeKnockback(0.9, -toAttacker.x, -toAttacker.z);
                            player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 60, 0, false, false, true));
                            player.getWorld().playSound(null, player.getX(), player.getY(), player.getZ(),
                                    SoundEvents.BLOCK_AMETHYST_CLUSTER_BREAK, SoundCategory.PLAYERS, 1.1F, 1.3F);
                            if (player.getWorld() instanceof ServerWorld sw) {
                                sw.spawnParticles(ParticleTypes.PORTAL,
                                        livingAttacker.getX(), livingAttacker.getY() + 1.0, livingAttacker.getZ(),
                                        18, 0.4, 0.5, 0.4, 0.1);
                            }
                        }
                    }
                }
            }
            return true;
        });
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("Renvoie 5 dégâts cristallins + recul aux attaquants bloqués").formatted(Formatting.LIGHT_PURPLE));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
