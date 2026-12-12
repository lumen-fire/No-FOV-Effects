package me.lumen.noFOVEffects.listeners;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerAbilities;
import me.lumen.noFOVEffects.NoFOVEffects;
import me.lumen.noFOVEffects.datastorage.Database;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class PacketListener implements com.github.retrooper.packetevents.event.PacketListener {
    public static PacketListener LISTENER = new PacketListener();
    private PacketListener(){}

    @Override
    public void onPacketSend(@NotNull PacketSendEvent event){
        if (event.getPacketType() != PacketType.Play.Server.PLAYER_ABILITIES) return;
        WrapperPlayServerPlayerAbilities wrapper = new WrapperPlayServerPlayerAbilities(event);
        Player player = event.getPlayer();

        if (player.isSprinting()) {
            wrapper.setFOVModifier(Database.get().getSprintModifier(player));
        } else {
            wrapper.setFOVModifier(NoFOVEffects.NO_FOV_MODIFIER);
        }

        event.markForReEncode(true);
    }
}
