package me.lumen.noFOVEffects.listeners;

import me.lumen.noFOVEffects.datastorage.Database;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jetbrains.annotations.NotNull;

public class ConnectionListener implements Listener {
    public static final ConnectionListener LISTENER = new ConnectionListener();
    private ConnectionListener(){}

    @EventHandler
    public void onJoin(@NotNull PlayerJoinEvent event){
        Player player = event.getPlayer();
        Database.get().cacheSprintModifier(player);
    }

    @EventHandler
    public void onLeave(@NotNull PlayerQuitEvent event){
        Player player = event.getPlayer();
        Database.get().unCacheSprintModifier(player);
    }
}
