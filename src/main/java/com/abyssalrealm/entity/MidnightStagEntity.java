package com.abyssalrealm.entity;

import com.abyssalrealm.block.ModBlocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class MidnightStagEntity extends PathAwareEntity {
    private boolean tamed = false;

    public MidnightStagEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
        this.setStepHeight(1.2F);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 28.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.30);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new EscapeDangerGoal(this, 1.45));
        this.goalSelector.add(2, new TemptGoal(this, 1.15, Ingredient.ofItems(ModBlocks.GLOWING_ABYSS_MUSHROOM.asItem()), false));
        this.goalSelector.add(3, new WanderAroundFarGoal(this, 0.9));
        this.goalSelector.add(4, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(5, new LookAroundGoal(this));
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        if (stack.isOf(ModBlocks.GLOWING_ABYSS_MUSHROOM.asItem())) {
            if (!this.getWorld().isClient()) {
                this.tamed = true;
                this.heal(8.0F);
                this.setPersistent();
                if (!player.getAbilities().creativeMode) stack.decrement(1);
                this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                        SoundEvents.ENTITY_HORSE_EAT, SoundCategory.NEUTRAL, 1.0F, 1.2F);
            } else {
                for (int i = 0; i < 8; i++) {
                    this.getWorld().addParticle(ParticleTypes.HEART,
                            this.getX() + (this.random.nextDouble() - 0.5),
                            this.getY() + 1.4,
                            this.getZ() + (this.random.nextDouble() - 0.5), 0, 0.05, 0);
                }
            }
            return ActionResult.success(this.getWorld().isClient());
        }
        if (this.tamed && !this.hasPassengers()) {
            if (!this.getWorld().isClient()) {
                player.startRiding(this);
            }
            return ActionResult.success(this.getWorld().isClient());
        }
        return super.interactMob(player, hand);
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        return this.getFirstPassenger() instanceof PlayerEntity p ? p : null;
    }

    @Override
    public void travel(Vec3d movementInput) {
        if (this.isAlive() && this.hasPassengers() && this.getControllingPassenger() instanceof PlayerEntity rider) {
            this.setYaw(rider.getYaw());
            this.prevYaw = this.getYaw();
            this.setPitch(rider.getPitch() * 0.5F);
            this.setRotation(this.getYaw(), this.getPitch());
            this.bodyYaw = this.getYaw();
            this.headYaw = this.bodyYaw;
            float sideways = rider.sidewaysSpeed * 0.5F;
            float forward = rider.forwardSpeed;
            if (forward <= 0.0F) forward *= 0.25F;
            this.setMovementSpeed((float) this.getAttributeValue(EntityAttributes.GENERIC_MOVEMENT_SPEED) * 1.15F);
            super.travel(new Vec3d(sideways, movementInput.y, forward));
        } else {
            super.travel(movementInput);
        }
    }

    @Override
    public double getMountedHeightOffset() {
        return 1.25;
    }
}
