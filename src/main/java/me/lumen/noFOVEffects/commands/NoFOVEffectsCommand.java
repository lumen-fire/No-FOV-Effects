package me.lumen.noFOVEffects.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import me.lumen.noFOVEffects.NoFOVEffects;
import me.lumen.noFOVEffects.messages.Message;

import java.util.function.Predicate;

public class NoFOVEffectsCommand {
    private static final Predicate<CommandSourceStack> RELOAD = source -> source.getSender().hasPermission("nofoveffects.reload");
    private static final Predicate<CommandSourceStack> VERSION = source -> source.getSender().hasPermission("nofoveffects.version");

    public static final LiteralCommandNode<CommandSourceStack> COMMAND = Commands.literal("nofoveffects")
            .requires(RELOAD.or(VERSION))
            .then(Commands.literal("reload")
                    .requires(RELOAD)
                    .executes(context -> {
                        NoFOVEffects.get().reloadConfig();
                        NoFOVEffects.get().messages().sendMessage(Message.RELOAD, context.getSource().getSender());
                        return Command.SINGLE_SUCCESS;
                    })
            )
            .then(Commands.literal("version")
                    .requires(VERSION)
                    .executes(context -> {
                        String version = NoFOVEffects.get().getPluginMeta().getVersion();
                        NoFOVEffects.get().messages().sendMessage(Message.VERSION, context.getSource().getSender(), version);
                        return Command.SINGLE_SUCCESS;
                    })
            )
            .build();
}
