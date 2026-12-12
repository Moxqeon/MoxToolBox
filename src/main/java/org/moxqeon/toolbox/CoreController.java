package org.moxqeon.toolbox;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.SplitPane;
import javafx.scene.control.cell.CheckBoxListCell;
import javafx.scene.layout.StackPane;
import org.jetbrains.annotations.NotNull;
import org.moxqeon.app.App;
import org.moxqeon.toolbox.plugin.PluginItem;

import java.util.LinkedHashMap;
import java.util.Objects;

public final class CoreController {
    private final LinkedHashMap<String, PluginItem> plugins = new LinkedHashMap<>();
    @FXML
    private SplitPane menuPane;

    @FXML
    private ListView<String> menu;

    @FXML
    private StackPane main;

    @FXML
    public void initialize() {
        menu.setFixedCellSize(CoreApplication.ScreenSize.HEIGHT / 10);
        Platform.runLater(() -> {
            double width = menu.getWidth();
            menu.setMinWidth(width);
            menu.setMaxWidth(width);
        });
    }

    public void addPluginItem(@NotNull String name, @NotNull PluginItem item) {
        plugins.put(name, item);
    }

    public void removePluginItem(@NotNull String name) {
        plugins.remove(name);
    }

    public void loadMenu() {
        menu.setCellFactory(CheckBoxListCell.forListView(item -> plugins.get(item).selected));
        plugins.values().forEach(item -> item.selected.addListener((obs, oldValue, newValue) -> {
            if (newValue) item.plugin.enable();
            else item.plugin.disable();
        }));
        for (String key : plugins.keySet())
            menu.getItems().add(key);

        menu.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            if (!Objects.equals(newValue, oldValue)) {
                App.LOGGER.info("正在切换页面到{}", newValue);
                main.getChildren().clear();
                plugins.get(newValue).uiConsumer.accept(main);
            }
        });
    }
}