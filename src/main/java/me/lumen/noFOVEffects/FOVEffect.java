package me.lumen.noFOVEffects;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerAbilities;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public class FOVEffect {
    private final float modifier;

    public FOVEffect(float modifier) {
        this.modifier = modifier;
    }

    @Contract(value = "_ -> new", pure = true)
    public static @NotNull FOVEffect modifier(float modifier){
        return new FOVEffect(modifier);
    }

    public void send(@NotNull Player player){
        WrapperPlayServerPlayerAbilities wrapper = new WrapperPlayServerPlayerAbilities(
                player.isInvulnerable(),
                player.isFlying(),
                player.getAllowFlight(),
                player.getGameMode().equals(GameMode.CREATIVE),
                player.getFlySpeed(),
                modifier
        );

        PacketEvents.getAPI().getPlayerManager().sendPacket(player, wrapper);
    }



}
