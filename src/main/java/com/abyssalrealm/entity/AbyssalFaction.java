package com.abyssalrealm.entity;

import com.abyssalrealm.entity.boss.ForgedTitanBossEntity;
import com.abyssalrealm.entity.boss.VoidArchonBossEntity;
import net.minecraft.entity.Entity;

/**
 * Shared faction check so Abyssal Realm hostile mobs and bosses never attack or damage each other.
 */
public final class AbyssalFaction {
    private AbyssalFaction() {}

    public static boolean isAlly(Entity entity) {
        return entity instanceof ShadowStalkerEntity
                || entity instanceof CrystalSentinelEntity
                || entity instanceof RockColossusEntity
                || entity instanceof VoidArchonBossEntity
                || entity instanceof ForgedTitanBossEntity
                || entity instanceof CanopyWeaverEntity
                || entity instanceof SporeLurkerEntity
                || entity instanceof PrismWispEntity
                || entity instanceof ObsidianHoundEntity
                || entity instanceof MagmaCrawlerEntity
                || entity instanceof CinderWraithEntity;
    }
}
