package com.abyssalrealm.world;

import com.abyssalrealm.AbyssalRealm;
import com.abyssalrealm.block.AbyssalPortalBlock;
import com.abyssalrealm.world.structure.DungeonGenerator;
import com.abyssalrealm.world.structure.DungeonSpawner;
import net.minecraft.util.math.BlockPos;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;

import static net.minecraft.server.command.CommandManager.literal;

public class AbyssalCommands {
    public static void registerCommands() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(literal("abyssalrealm")
                    .requires(source -> source.hasPermissionLevel(2))
                    .then(literal("spawn_citadel")
                            .executes(context -> {
                                ServerCommandSource source = context.getSource();
                                ServerPlayerEntity player = source.getPlayer();
                                if (player != null) {
                                    DungeonGenerator.generateSunkenCitadel((ServerWorld) player.getWorld(), player.getBlockPos().down());
                                    source.sendFeedback(() -> Text.literal("La Citadelle Engloutie a été générée avec succès !"), true);
                                    return 1;
                                }
                                return 0;
                            })
                    )
                    .then(literal("spawn_colosseum")
                            .executes(context -> {
                                ServerCommandSource source = context.getSource();
                                ServerPlayerEntity player = source.getPlayer();
                                if (player != null) {
                                    DungeonGenerator.generateAstralColosseum((ServerWorld) player.getWorld(), player.getBlockPos().down());
                                    source.sendFeedback(() -> Text.literal("Le Colisée Astral a été généré avec succès !"), true);
                                    return 1;
                                }
                                return 0;
                            })
                    )
                    .then(literal("tp_dimension")
                            .executes(context -> {
                                ServerCommandSource source = context.getSource();
                                ServerPlayerEntity player = source.getPlayer();
                                if (player != null) {
                                    ServerWorld targetWorld = source.getServer().getWorld(AbyssalRealm.ABYSSAL_REALM_WORLD_KEY);
                                    if (targetWorld != null) {
                                        AbyssalPortalBlock.teleportPlayerToDimension(player, (ServerWorld) player.getWorld(), targetWorld);
                                        source.sendFeedback(() -> Text.literal("Téléportation vers l'Abyssal Realm !"), true);
                                        return 1;
                                    }
                                }
                                return 0;
                            })
                    )
                    .then(literal("locate_citadel")
                            .executes(context -> {
                                ServerCommandSource source = context.getSource();
                                ServerPlayerEntity player = source.getPlayer();
                                if (player != null) {
                                    BlockPos pos = DungeonSpawner.findNearestDungeon((ServerWorld) player.getWorld(), player.getBlockPos(), true);
                                    if (pos != null) {
                                        source.sendFeedback(() -> Text.literal("Citadelle Engloutie la plus proche : X=" + pos.getX() + " Z=" + pos.getZ() + " (/tp @s " + pos.getX() + " 80 " + pos.getZ() + ")"), false);
                                        return 1;
                                    }
                                }
                                return 0;
                            })
                    )
                    .then(literal("locate_colosseum")
                            .executes(context -> {
                                ServerCommandSource source = context.getSource();
                                ServerPlayerEntity player = source.getPlayer();
                                if (player != null) {
                                    BlockPos pos = DungeonSpawner.findNearestDungeon((ServerWorld) player.getWorld(), player.getBlockPos(), false);
                                    if (pos != null) {
                                        source.sendFeedback(() -> Text.literal("Colisée Astral le plus proche : X=" + pos.getX() + " Z=" + pos.getZ() + " (/tp @s " + pos.getX() + " 80 " + pos.getZ() + ")"), false);
                                        return 1;
                                    }
                                }
                                return 0;
                            })
                    )
            );
        });
    }
}
