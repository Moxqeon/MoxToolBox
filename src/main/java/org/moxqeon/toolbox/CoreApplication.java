package org.moxqeon.toolbox;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import org.moxqeon.app.App;
import org.moxqeon.app.api.plugin.Plugin;

public class CoreApplication extends Application {
    public static CoreController controller;
    public static Scene scene;
    public static final double WIDTH = Screen.getPrimary().getBounds().getWidth() / 2;
    public static final double HEIGHT = Screen.getPrimary().getBounds().getHeight() / 2;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(CoreApplication.class.getResource("ui-config.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), WIDTH, HEIGHT);
        controller = fxmlLoader.getController();
        CoreApplication.scene = scene;
        stage.setTitle("Moxqeon的工具箱");
        stage.setScene(scene);
        stage.show();
        App.LOGGER.info("工具箱启动成功");
        App.init();
        for (Plugin plugin : App.pluginManager.plugins())
            App.LOGGER.info("正在加载插件: {}", plugin.getName());
        controller.loadMenu();
        stage.setOnCloseRequest(event -> {
            App.EXECUTOR.shutdownNow();
            for (Plugin plugin : App.pluginManager.plugins()) {
                plugin.disable();
            }
            System.exit(0);
        });
    }
}