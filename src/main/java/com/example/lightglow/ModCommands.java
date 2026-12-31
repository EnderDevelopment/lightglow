package com.example.lightglow;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.Commands;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("lightglow").executes(context -> {
                    context.getSource().sendSuccess(
                            () -> Component.literal("LightGlow is active! Hold a Light Orb and right-click to glow."),
                            false);
                    return Command.SINGLE_SUCCESS;
                })));
    }
}
