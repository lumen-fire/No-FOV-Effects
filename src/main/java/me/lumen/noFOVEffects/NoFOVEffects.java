package me.lumen.noFOVEffects;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import me.lumen.noFOVEffects.commands.NoFOVEffectsCommand;
import me.lumen.noFOVEffects.commands.SprintModifierCommand;
import me.lumen.noFOVEffects.datastorage.Database;
import me.lumen.noFOVEffects.listeners.PacketListener;
import me.lumen.noFOVEffects.listeners.ConnectionListener;
import me.lumen.noFOVEffects.listeners.SprintListener;
import me.lumen.noFOVEffects.messages.MessagesManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public final class NoFOVEffects extends JavaPlugin {
    public static final float NO_FOV_MODIFIER = 0.1f;

    private static NoFOVEffects instance;

    public static NoFOVEffects get() {
        return instance;
    }

    @Override
    public void onEnable() {
        // Plugin startup logic

        instance = this;

        saveDefaultConfig();

        Database.get().createTable();

        //Events
        getServer().getPluginManager().registerEvents(SprintListener.LISTENER, this);
        getServer().getPluginManager().registerEvents(ConnectionListener.LISTENER, this);
        PacketEvents.getAPI().getEventManager().registerListener(PacketListener.LISTENER, PacketListenerPriority.NORMAL);

        //Commands
        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            Commands registrar = event.registrar();
            registrar.register(NoFOVEffectsCommand.COMMAND, "Main plugin command");
            registrar.register(SprintModifierCommand.COMMAND, "Set your sprint modifier");
        });
    }

    public float defaultSprintModifier(){
        return (float) getConfig().getDouble("default-sprint-fov-modifier", 0.13);
    }

    @Contract(" -> new")
    public @NotNull MessagesManager messages(){
        return new MessagesManager(getConfig().getConfigurationSection("messages"));
    }
}
