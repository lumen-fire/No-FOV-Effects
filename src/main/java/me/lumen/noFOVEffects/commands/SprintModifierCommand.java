package me.lumen.noFOVEffects.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import me.lumen.noFOVEffects.NoFOVEffects;
import me.lumen.noFOVEffects.NoFOVEffectsBootstrap;
import me.lumen.noFOVEffects.datastorage.Database;
import me.lumen.noFOVEffects.messages.Message;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SprintModifierCommand {
    public static final SimpleCommandExceptionType NOT_PLAYER = new SimpleCommandExceptionType(new LiteralMessage("Only players can use this command!"));

    public static final LiteralCommandNode<CommandSourceStack> COMMAND = Commands.literal("sprint-modifier")
            .requires(source -> source.getSender().hasPermission("nofoveffects.sprint-modifier"))
            .executes(context -> {
                Player player = getPlayer(context.getSource());
                NoFOVEffectsBootstrap.showDialog(player);
                return Command.SINGLE_SUCCESS;
            })
            .then(Commands.argument("fov-modifier", FloatArgumentType.floatArg(0.000001f, 0.1f))
                    .executes(context -> {
                        Player player = getPlayer(context.getSource());
                        float modifier = FloatArgumentType.getFloat(context, "fov-modifier");
                        Database.get().setSprintModifier(player, modifier);
                        NoFOVEffects.get().messages().sendMessage(Message.SPRINT_MODIFIER, player, Float.toString(modifier));
                        return (int) modifier;
                    })
            )
            .then(Commands.literal("none")
                    .executes(context -> {
                        Player player = getPlayer(context.getSource());
                        Database.get().setSprintModifier(player, NoFOVEffects.NO_FOV_MODIFIER);
                        NoFOVEffects.get().messages().sendMessage(Message.SPRINT_MODIFIER, player, "no FOV modifier");
                        return Command.SINGLE_SUCCESS;
                    })
            )
            .build();

    private static Player getPlayer(@NotNull CommandSourceStack source) throws CommandSyntaxException {
        if (!(source.getExecutor() instanceof Player player)) {
            throw NOT_PLAYER.create();
        }
        return player;
    }
}
