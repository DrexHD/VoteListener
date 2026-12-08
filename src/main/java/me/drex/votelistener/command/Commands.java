package me.drex.votelistener.command;

import com.mojang.brigadier.CommandDispatcher;
import me.drex.votelistener.config.ConfigManager;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.PermissionLevel;

import static net.minecraft.commands.Commands.literal;

public class Commands {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            literal("votelistener").requires(PermissionPredicates.require(Identifier.fromNamespaceAndPath("votelistener", "reload"), PermissionLevel.GAMEMASTERS)).then(
                literal("reload").executes(context -> {
                    if (ConfigManager.load()) {
                        context.getSource().sendSuccess(() -> Component.literal("Config reloaded successfully!"), false);
                    } else {
                        context.getSource().sendFailure(Component.literal("Failed to reload config, check console for further information!"));
                    }
                    return 1;
                })
            )
        );
    }

}
