package com.example.appsonjava.L5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TitledPaneCheck_part6 extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        VBox root = new VBox(15);
        root.setPadding(new Insets(15));

        // Звичайний TitledPane
        VBox content1 = new VBox(8, new CheckBox("Звук"), new CheckBox("Сповіщення"));
        TitledPane pane1 = new TitledPane("Налаштування (звичайний)", content1);

        // Згорнутий при старті + без анімації
        VBox content2 = new VBox(8, new Label("Логін: admin"), new Button("Змінити пароль"));
        TitledPane pane2 = new TitledPane("Безпека (згорнутий, без анімації)", content2);
        pane2.setExpanded(false);
        pane2.setAnimated(false);

        // Заборона згортання
        VBox content3 = new VBox(8, new Label("Версія програми: 1.0.5"));
        TitledPane pane3 = new TitledPane("Про програму (не згортається)", content3);
        pane3.setCollapsible(false);

        root.getChildren().addAll(pane1, pane2, pane3);

        Scene scene = new Scene(root, 400, 350);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

}
