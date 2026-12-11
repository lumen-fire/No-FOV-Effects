package me.lumen.noFOVEffects.listeners;

import me.lumen.noFOVEffects.FOVEffect;
import me.lumen.noFOVEffects.NoFOVEffects;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerToggleSprintEvent;
import org.jetbrains.annotations.NotNull;

public class SprintListener implements Listener {
    public static SprintListener LISTENER = new SprintListener();
    private SprintListener(){}

    @EventHandler
    public void onToggleSprint(@NotNull PlayerToggleSprintEvent event){
        Player player = event.getPlayer();
        if (event.isSprinting()){
            FOVEffect.modifier(NoFOVEffects.get().defaultSprintModifier()).send(player);
        } else {
            FOVEffect.modifier(NoFOVEffects.NO_FOV_MODIFIER).send(player);
        }
    }
}
