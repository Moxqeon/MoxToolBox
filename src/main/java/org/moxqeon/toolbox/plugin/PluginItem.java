package org.moxqeon.toolbox.plugin;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.layout.StackPane;
import manifold.ext.props.rt.api.val;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.app.api.plugin.Plugin;

import java.util.function.Consumer;

/**
 * 插件的界面模型，用于在主界面中关联一个插件及其界面渲染逻辑。
 *
 * <p>每个 {@code PluginItem} 实例对应一个已注册的插件，持有以下三类信息：</p>
 * <ul>
 *   <li>{@link #plugin}：插件本体，提供启用/禁用等生命周期能力；</li>
 *   <li>{@link #uiConsumer}：用于把插件界面渲染到内容区（{@link StackPane}）的消费者；</li>
 *   <li>{@link #selected}：反映插件启用状态的布尔属性，与菜单复选框双向绑定。</li>
 * </ul>
 */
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