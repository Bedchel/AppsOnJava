package com.example.appsonjava.L7;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EventHierarchyExample_part1 extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label logLabel = new Label("Взаємодійте нижче...");
        logLabel.setWrapText(true);

        // 1. ActionEvent (клік по кнопці або Enter у полі)
        Button actionBtn = new Button("Натисни");
        actionBtn.setOnAction(e -> {
            logLabel.setText(String.format("ActionEvent | Type: %s | Source: %s | Target: %s",
                    e.getEventType(),
                    e.getSource().getClass().getSimpleName(),
                    e.getTarget().getClass().getSimpleName()));
        });

        // 2. InputEvent -> KeyEvent (KEY_PRESSED, KEY_TYPED, KEY_RELEASED)
        TextField keyField = new TextField();
        keyField.setPromptText("Введіть текст (KeyEvent) або натисніть Enter...");
        keyField.setOnKeyPressed(e -> System.out.println("KEY_PRESSED: " + e.getCode()));
        keyField.setOnKeyTyped(e -> logLabel.setText("KeyEvent (KEY_TYPED): символ '" + e.getCharacter() + "'"));
        keyField.setOnKeyReleased(e -> System.out.println("KEY_RELEASED: " + e.getCode()));

        // 3. InputEvent -> MouseEvent та ScrollEvent
        Label mouseArea = new Label("Наведіть, клікніть або покрутіть коліщатко миші тут");
        mouseArea.setStyle("-fx-border-color: #0078d7; -fx-padding: 15; -fx-background-color: #f0f8ff;");
        mouseArea.setMaxWidth(Double.MAX_VALUE);

        mouseArea.setOnMouseEntered(e -> logLabel.setText("MouseEvent: MOUSE_ENTERED"));
        mouseArea.setOnMousePressed(e -> System.out.println("MouseEvent: MOUSE_PRESSED"));
        mouseArea.setOnMouseReleased(e -> System.out.println("MouseEvent: MOUSE_RELEASED"));
        mouseArea.setOnMouseClicked(e -> logLabel.setText("MouseEvent: MOUSE_CLICKED (кнопка: " + e.getButton() + ")"));
        mouseArea.setOnMouseMoved(e -> System.out.println("MOUSE_MOVED: x=" + (int) e.getX() + ", y=" + (int) e.getY()));
        mouseArea.setOnScroll(e -> logLabel.setText("ScrollEvent: deltaY = " + e.getDeltaY()));

        // 4. WindowEvent (події життєвого циклу Stage)
        primaryStage.setOnShowing(e -> System.out.println("WindowEvent: WINDOW_SHOWING (вікно відкривається)"));
        primaryStage.setOnCloseRequest(e -> System.out.println("WindowEvent: WINDOW_CLOSE_REQUEST (спроба закрити вікно)"));

        VBox root = new VBox(12, actionBtn, keyField, mouseArea, logLabel);
        root.setPadding(new Insets(15));

        primaryStage.setScene(new Scene(root, 430, 260));
        primaryStage.show();
    }
}