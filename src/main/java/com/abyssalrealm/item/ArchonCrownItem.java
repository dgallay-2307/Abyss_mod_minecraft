package com.abyssalrealm.item;

import com.abyssalrealm.entity.attack.VoidSingularityEntity;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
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

public class ArchonCrownItem extends ArmorItem {
    public ArchonCrownItem(Settings settings) {
        super(SpecialArmorMaterials.ARCHON_CROWN, Type.HELMET, settings);
    }

    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);
        if (!world.isClient() && entity instanceof PlayerEntity player) {
            if (player.getEquippedStack(EquipmentSlot.HEAD) == stack && world.getTime() % 20 == 0) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 300, 0, false, false, true));
            }
        }
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (user.isSneaking()) {
            if (!world.isClient()) {
                Vec3d center = user.getEyePos().add(user.getRotationVec(1.0F).multiply(6.0));
                VoidSingularityEntity singularity = new VoidSingularityEntity(world, center.x, center.y, center.z);
                world.spawnEntity(singularity);

                world.playSound(null, center.x, center.y, center.z,
                        SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.PLAYERS, 1.3F, 0.55F);

                Box pullBox = Box.of(center, 18.0, 12.0, 18.0);
                for (LivingEntity target : world.getNonSpectatingEntities(LivingEntity.class, pullBox)) {
                    if (target != user && !target.isTeammate(user)) {
                        Vec3d pull = center.subtract(target.getPos()).normalize().multiply(1.35);
                        target.setVelocity(pull.x, Math.max(0.2, pull.y * 0.6), pull.z);
                        target.velocityModified = true;
                        target.damage(world.getDamageSources().magic(), 8.0F);
                        target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 1));
                    }
                }
                if (world instanceof ServerWorld sw) {
                    sw.spawnParticles(ParticleTypes.PORTAL, center.x, center.y, center.z, 60, 2.0, 1.5, 2.0, 0.4);
                    sw.spawnParticles(ParticleTypes.DRAGON_BREATH, center.x, center.y, center.z, 25, 1.4, 1.0, 1.4, 0.08);
                }
                stack.damage(2, user, p -> p.sendToolBreakStatus(hand));
            }
            user.getItemCooldownManager().set(this, 160); // 8s cooldown
            return TypedActionResult.success(stack, world.isClient());
        }
        return super.use(world, user, hand);
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("Portée : Vision Nocturne & Rôdeurs d'Ombre neutres").formatted(Formatting.LIGHT_PURPLE));
        tooltip.add(Text.literal("Sneak + Clic-Droit (en main) : Singularité du Vide").formatted(Formatting.AQUA));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
