package org.moxqeon.toolbox;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.cell.CheckBoxListCell;
import javafx.scene.layout.StackPane;
import org.moxqeon.app.App;
import org.moxqeon.toolbox.plugin.PluginItem;

import java.util.LinkedHashMap;
import java.util.Objects;

/**
 * 主界面的 FXML 控制器，同时充当插件注册表。
 *
 * <p>该类继承 {@link LinkedHashMap}{@code <String, PluginItem>}，
 * 以插件名称作为键、以对应的 {@link PluginItem} 作为值，
 * 统一管理所有已加载的插件及其界面渲染入口。</p>
 *
 * <p>其主要职责包括：</p>
 * <ul>
 *   <li>初始化左侧菜单（{@link ListView}）与右侧内容区（{@link StackPane}）的布局；</li>
 *   <li>为菜单项绑定复选框，控制对应插件的启用/禁用；</li>
 *   <li>监听菜单选中事件，在内容区中切换并渲染当前插件的界面。</li>
 * </ul>
 */
public class CoreController extends LinkedHashMap<String, PluginItem> {

    @FXML
    private ListView<String> menu;

    @FXML
    private StackPane main;

    @FXML
    public void initialize() {
        menu.setFixedCellSize(CoreApplication.HEIGHT / 10);
        Platform.runLater(() -> {
            double width = menu.getWidth();
            menu.setMinWidth(width);
            menu.setMaxWidth(width);
        });
    }

    public void loadMenu() {
        menu.setCellFactory(CheckBoxListCell.forListView(item -> get(item).selected));
        values().forEach(item -> item.selected.addListener((obs, oldValue, newValue) -> {
            if (newValue) item.plugin.enable();
            else item.plugin.disable();
        }));
        for (String key : keySet())
            menu.getItems().add(key);

        menu.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            if (!Objects.equals(newValue, oldValue)) {
                App.LOGGER.info("正在切换页面到{}", newValue);
                main.getChildren().clear();
                get(newValue).uiConsumer.accept(main);
            }
        });
    }
}