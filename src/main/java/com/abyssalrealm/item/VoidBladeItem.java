package com.abyssalrealm.item;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class VoidBladeItem extends SwordItem {
    public VoidBladeItem(ToolMaterial toolMaterial, int attackDamage, float attackSpeed, Settings settings) {
        super(toolMaterial, attackDamage, attackSpeed, settings);
    }

    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        // Perform dash
        Vec3d look = user.getRotationVec(1.0F);
        user.setVelocity(look.x * 2.2, Math.max(0.2, look.y * 1.4), look.z * 2.2);
        user.velocityModified = true;

        world.playSound(null, user.getX(), user.getY(), user.getZ(),
                SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.PLAYERS, 1.0F, 1.2F);
        world.playSound(null, user.getX(), user.getY(), user.getZ(),
                SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, SoundCategory.PLAYERS, 1.2F, 0.8F);

        if (!world.isClient() && world instanceof ServerWorld serverWorld) {
            // Spawn trail particles along dash
            for (int i = 0; i < 20; i++) {
                double progress = i / 20.0;
                double px = user.getX() + look.x * progress * 5.0;
                double py = user.getY() + 0.5 + look.y * progress * 5.0;
                double pz = user.getZ() + look.z * progress * 5.0;
                serverWorld.spawnParticles(ParticleTypes.PORTAL, px, py, pz, 4, 0.2, 0.2, 0.2, 0.05);
                serverWorld.spawnParticles(ParticleTypes.DRAGON_BREATH, px, py, pz, 2, 0.1, 0.1, 0.1, 0.02);
            }

            // Damage nearby enemies in dash direction
            Box attackBox = user.getBoundingBox().expand(3.0, 1.5, 3.0);
            List<LivingEntity> targets = world.getNonSpectatingEntities(LivingEntity.class, attackBox);
            DamageSource damageSource = world.getDamageSources().playerAttack(user);
            for (LivingEntity target : targets) {
                if (target != user && !target.isTeammate(user)) {
                    target.damage(damageSource, 14.0F);
                    target.takeKnockback(1.0, -look.x, -look.z);
                    serverWorld.spawnParticles(ParticleTypes.SONIC_BOOM, target.getX(), target.getY() + 1.0, target.getZ(), 1, 0, 0, 0, 0);
                }
            }
        }

        user.getItemCooldownManager().set(this, 60); // 3 seconds cooldown
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("item.abyssalrealm.void_blade.desc").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC));
        tooltip.add(Text.translatable("item.abyssalrealm.void_blade.ability").formatted(Formatting.LIGHT_PURPLE));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
