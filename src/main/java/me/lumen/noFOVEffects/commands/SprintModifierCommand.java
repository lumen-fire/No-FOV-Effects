package me.lumen.noFOVEffects.commands;

import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import me.lumen.noFOVEffects.datastorage.Database;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SprintModifierCommand {
    public static final SimpleCommandExceptionType NOT_PLAYER = new SimpleCommandExceptionType(new LiteralMessage("Only players can use this command!"));

    public static final LiteralCommandNode<CommandSourceStack> COMMAND = Commands.literal("sprint-modifier")
            .then(Commands.argument("fov-modifier", FloatArgumentType.floatArg(0.1f, 0.5f))
                    .executes(context -> {
                        Player player = getPlayer(context.getSource());
                        float modifier = FloatArgumentType.getFloat(context, "fov-modifier");
                        Database.get().setSprintModifier(player, modifier);
                        return (int) modifier;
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
