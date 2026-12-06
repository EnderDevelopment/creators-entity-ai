package com.example.aimaker;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntitySpawnReason;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("aimaker")
                    .then(Commands.literal("spawn").executes(ctx -> {
                        var source = ctx.getSource();
                        var player = source.getPlayerOrException();
                        MakerGolemEntity golem = ModEntities.MAKER_GOLEM.spawn(
                                source.getLevel(), player.blockPosition(), EntitySpawnReason.COMMAND);
                        if (golem != null) {
                            source.sendSuccess(() -> Component.literal("Maker Golem spawned!"), true);
                            return Command.SINGLE_SUCCESS;
                        }
                        source.sendFailure(Component.literal("Could not spawn Maker Golem here."));
                        return 0;
                    }))
                    .then(Commands.literal("count").then(Commands.argument("entity", EntityArgument.entities())
                            .executes(ctx -> {
                                int n = EntityArgument.getEntities(ctx, "entity").size();
                                ctx.getSource().sendSuccess(() -> Component.literal("Matched entities: " + n), false);
                                return n;
                            }))));
        });
    }
}
