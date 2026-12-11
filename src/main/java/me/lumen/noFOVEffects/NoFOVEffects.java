package me.lumen.noFOVEffects;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import me.lumen.noFOVEffects.listeners.PacketListener;
import me.lumen.noFOVEffects.listeners.SprintListener;
import org.bukkit.plugin.java.JavaPlugin;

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

        getServer().getPluginManager().registerEvents(SprintListener.LISTENER, this);
        PacketEvents.getAPI().getEventManager().registerListener(PacketListener.LISTENER, PacketListenerPriority.NORMAL);
    }

    public float defaultSprintModifier(){
        return (float) getConfig().getDouble("default-sprint-fov-modifier", 0.13);
    }
}
