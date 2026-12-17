package org.moxqeon.toolbox;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import org.moxqeon.app.App;
import org.moxqeon.app.api.plugin.Plugin;


/**
 * 工具箱的核心 JavaFX 应用类，是整个程序的图形界面入口。
 *
 * <p>作为 {@link Application} 的子类，负责在应用启动时完成以下初始化工作：</p>
 * <ul>
 *   <li>加载主界面布局文件 {@code ui-config.fxml}，构建主 {@link Scene}；</li>
 *   <li>获取并缓存主界面控制器 {@link CoreController}；</li>
 *   <li>初始化应用核心 {@link App}，并枚举、加载所有插件；</li>
 *   <li>通过控制器填充主菜单；</li>
 *   <li>注册窗口关闭回调，关闭线程池并禁用全部插件后退出。</li>
 * </ul>
 */
public class CoreApplication extends Application {
    public static CoreController controller;
    public static Scene scene;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(CoreApplication.class.getResource("ui-config.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), ScreenSize.WIDTH, ScreenSize.HEIGHT);
        controller = fxmlLoader.getController();
        CoreApplication.scene = scene;
        stage.setTitle("Moxqeon的工具箱");
        stage.setScene(scene);
        stage.show();
        App.LOGGER.info("工具箱启动成功");
        App.init();
        for (Plugin plugin : App.PLUGIN_MANAGER.plugins())
            App.LOGGER.info("正在加载插件: {}", plugin.getName());
        controller.loadMenu();
        stage.setOnCloseRequest(event -> {
            App.EXECUTOR.shutdownNow();
            for (Plugin plugin : App.PLUGIN_MANAGER.plugins())
                plugin.disable();
            System.exit(0);
        });
    }

    public static final class ScreenSize {
        public static final double WIDTH = Screen.getPrimary().getBounds().getWidth() / 2;
        public static final double HEIGHT = Screen.getPrimary().getBounds().getHeight() / 2;
    }
}