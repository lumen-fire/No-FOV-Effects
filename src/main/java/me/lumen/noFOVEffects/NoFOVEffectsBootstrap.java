package me.lumen.noFOVEffects;

import io.papermc.paper.dialog.Dialog;
import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.plugin.configuration.PluginMeta;
import io.papermc.paper.registry.RegistryAccess;
import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.type.DialogType;
import io.papermc.paper.registry.event.RegistryEvents;
import io.papermc.paper.registry.keys.DialogKeys;
import me.lumen.noFOVEffects.datastorage.Database;
import me.lumen.noFOVEffects.messages.Message;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.intellij.lang.annotations.Subst;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
import java.util.List;

@SuppressWarnings({"UnstableApiUsage", "unused"})
public class NoFOVEffectsBootstrap implements PluginBootstrap {
    private static Key KEY;

    @Override
    public void bootstrap(@NotNull BootstrapContext context) {
        @Subst("") PluginMeta meta = context.getPluginMeta();
        KEY = Key.key(meta.namespace(), "sprint_configuration");
        context.getLifecycleManager().registerEventHandler(
                RegistryEvents.DIALOG.compose(),
                event -> event.registry().register(
                        DialogKeys.create(KEY),
                        builder -> {
                            ActionButton confirm = ActionButton.builder(Component.text("Confirm", NamedTextColor.GREEN))
                                    .action(DialogAction.customClick((response, audience) -> {
                                        if (!(audience instanceof Player player)) return;
                                        Float input = response.getFloat("modifier");
                                        if (input == null) return;

                                        float modifier = 0.1f - input;
                                        if (modifier == 0.1f) modifier = 0;

                                        Database.get().setSprintModifier(player, modifier);
                                        NoFOVEffects.get().messages().sendMessage(Message.SPRINT_MODIFIER, player, Float.toString(Math.round(modifier * 1000) / 1000f));
                                    }, ClickCallback.Options.builder().uses(ClickCallback.UNLIMITED_USES).lifetime(Duration.ofDays(1000)).build()))
                                    .build();

                            ActionButton cancel = ActionButton.builder(Component.text("Cancel", NamedTextColor.RED)).build();

                            builder
                                    .base(DialogBase.builder(Component.text("Set Sprint FOV Modifier", NamedTextColor.LIGHT_PURPLE))
                                            .inputs(List.of(DialogInput.numberRange("modifier", Component.text("FOV Modifier", NamedTextColor.LIGHT_PURPLE), 0f, 0.099f).labelFormat("§5⬅ Less warping || More warping ➡").build()))
                                            .build())
                                    .type(DialogType.confirmation(confirm, cancel));
                        }
                )
        );
    }

    public static void showDialog(Player viewer){
        Dialog dialog = RegistryAccess.registryAccess().getRegistry(RegistryKey.DIALOG).get(KEY);
        if (dialog == null) {
            NoFOVEffects.get().getLogger().warning("Dialog " + KEY.asString() + " missing!");
            return;
        }
        viewer.showDialog(dialog);
    }
}
