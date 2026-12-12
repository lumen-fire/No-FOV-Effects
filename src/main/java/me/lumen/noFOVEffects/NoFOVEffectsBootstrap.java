package me.lumen.noFOVEffects;

import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.plugin.configuration.PluginMeta;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.event.RegistryEvents;
import io.papermc.paper.registry.keys.DialogKeys;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.intellij.lang.annotations.Subst;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@SuppressWarnings({"UnstableApiUsage", "unused"})
public class NoFOVEffectsBootstrap implements PluginBootstrap {

    @Override
    public void bootstrap(@NotNull BootstrapContext context) {
//        @Subst("") PluginMeta meta = context.getPluginMeta();
//        context.getLifecycleManager().registerEventHandler(
//                RegistryEvents.DIALOG.compose(),
//                event -> event.registry().register(
//                        DialogKeys.create(Key.key(meta.namespace(), "sprint_configuration")),
//                        builder -> builder
//                                .base(DialogBase.builder(Component.text("Set Sprint FOV Modifier", NamedTextColor.LIGHT_PURPLE))
//                                        .inputs(List.of(DialogInput.numberRange("modifier", Component.text("FOV Modifier", NamedTextColor.LIGHT_PURPLE), 0.1f, 0.5f).build()))
//                                        .build()
//                                )
//                )
//        );
    }
}
