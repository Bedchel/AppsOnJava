package com.example.appsonjava.L5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AccordionCheck_part7 extends Application {
    @Override
    public void start(Stage primaryStage) {
        TitledPane paneGeneral = new TitledPane("1. Загальні налаштування",
                new VBox(8, new CheckBox("Запускати разом із системою"), new CheckBox("Темна тема")));

        TitledPane paneNetwork = new TitledPane("2. Мережа та проксі",
                new VBox(8, new Label("Порт: 8080"), new Button("Перевірити з'єднання")));

        TitledPane paneAccount = new TitledPane("3. Обліковий запис",
                new VBox(8, new Label("Користувач: Admin"), new Button("Вийти")));

        Accordion accordion = new Accordion();
        accordion.getPanes().addAll(paneGeneral, paneNetwork, paneAccount);

        // За замовчуванням панелі закриті.
        // Щоб відкрити потрібну при старті
        accordion.setExpandedPane(paneNetwork);

        accordion.expandedPaneProperty().addListener((obs, oldPane, newPane) -> {
            if (newPane != null) {
                System.out.println("Відкрито секцію: " + newPane.getText());
            } else {
                System.out.println("Усі секції згорнуто");
            }
        });

        SplitPane splitPane = new SplitPane(accordion, new StackPane(new Label("Вміст")));
        splitPane.setDividerPositions(0.35);
        SplitPane.setResizableWithParent(accordion, false);

        Scene scene = new Scene(splitPane, 400, 320);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}