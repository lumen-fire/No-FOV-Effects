package me.lumen.noFOVEffects.messages;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.tag.Tag;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.configuration.ConfigurationSection;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

public enum Message {
    RELOAD("reload", "<green>Reloaded NoFOVEffects"),
    VERSION(string -> TagResolver.builder().tag("version", Tag.selfClosingInserting(Component.text(string))), "version", "<green>Running version <version> of NoFOVEffects"),
    SPRINT_MODIFIER(string -> {
        if (string.equals("0.0")) string = "no FOV modifier";
        return TagResolver.builder().tag("modifier", Tag.selfClosingInserting(Component.text(string)));
    }, "sprint-modifier", "<green>Set sprint FOV modifier to <modifier>");


    private final Function<String, TagResolver.Builder> replacer;
    private final String key;
    private final String def;
    Message(Function<String, TagResolver.Builder> replacer, String key, String def){
        this.replacer = replacer;
        this.key = key;
        this.def = def;
    }

    Message(String key, String def){
        this.key = key;
        this.def = def;
        this.replacer = (ignored) -> TagResolver.builder();
    }


    public String getMessage(@NotNull ConfigurationSection section){
        return section.getString(key, def);
    }

    public @NotNull TagResolver getTagResolver(String arg){
        return replacer.apply(arg).build();
    }

    public @NotNull TagResolver getTagResolver(){
        return getTagResolver("");
    }
}
