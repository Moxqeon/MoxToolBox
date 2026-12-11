package org.moxqeon.toolbox.plugin;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.layout.StackPane;
import manifold.ext.props.rt.api.val;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.app.api.plugin.Plugin;

import java.util.function.Consumer;

public final class PluginItem {
    public @val Plugin plugin;
    public @val Consumer<StackPane> uiConsumer;
    public @val SimpleBooleanProperty selected;

    public PluginItem(@NotNull Plugin plugin, @NotNull Consumer<StackPane> uiConsumer) {
        this.plugin = plugin;
        this.uiConsumer = uiConsumer;
        this.selected = new SimpleBooleanProperty(plugin.isEnabled());
    }
}