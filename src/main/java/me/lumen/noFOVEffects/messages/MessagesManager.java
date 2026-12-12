package me.lumen.noFOVEffects.messages;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.configuration.ConfigurationSection;
import org.jetbrains.annotations.NotNull;

public class MessagesManager {
    private final ConfigurationSection messages;

    public MessagesManager(ConfigurationSection messages) {
        this.messages = messages;
    }

    private void sendMessage(String text, Audience viewer, TagResolver resolver){
        Component message = MiniMessage.miniMessage().deserialize(text, viewer, resolver);
        viewer.sendMessage(message);
    }

    public void sendMessage(@NotNull Message message, Audience viewer, String arg){
        sendMessage(message.getMessage(messages), viewer, message.getTagResolver(arg));
    }

    public void sendMessage(@NotNull Message message, Audience viewer){
        sendMessage(message.getMessage(messages), viewer, message.getTagResolver());
    }
}
