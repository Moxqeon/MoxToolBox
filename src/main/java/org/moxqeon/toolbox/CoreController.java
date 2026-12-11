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