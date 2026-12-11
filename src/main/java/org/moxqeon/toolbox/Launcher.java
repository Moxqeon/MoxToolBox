package org.moxqeon.toolbox;

import javafx.application.Application;

/**
 * 工具箱的启动入口。
 *
 * <p>该类是整个程序的普通入口类，不继承 {@link Application}，
 * 而是通过 {@link Application#launch(Class, String...)} 委托启动
 * 真正的 JavaFX 应用 {@link CoreApplication}。</p>
 *
 * <p>将启动逻辑与 Application 子类解耦，可以避免部分运行环境下
 * 直接以 Application 子类作为主类启动时出现的 JavaFX 运行时未初始化等问题。</p>
 */
public class Launcher {
    public static void main(String[] args) {
        Application.launch(CoreApplication.class, args);
    }
}