package com.example.appsonjava.L6;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.function.UnaryOperator;

public class FocusExample_part2 extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label infoLabel = new Label("Натискайте Tab для переходу між полями");

        TextField firstField = new TextField();
        firstField.setPromptText("Поле 1 (фокус одразу при старті)");

        // 1. Відстеження отримання та втрати фокусу
        firstField.focusedProperty().addListener((obs, oldVal, isFocused) -> {
            if (isFocused) {
                infoLabel.setText("Поле 1 отримало фокус");
            } else {
                boolean isValid = !firstField.getText().isBlank();
                firstField.setStyle(isValid ? "" : "-fx-border-color: red;");
                infoLabel.setText(isValid ? "Поле 1 заповнене" : "Помилка: Поле 1 порожнє!");
            }
        });

        // Створення фільтра, що дозволяє лише дробові числа
        UnaryOperator<TextFormatter.Change> doubleFilter = change -> {
            String newText = change.getControlNewText();
            if (newText.matches("^[0-9]*\\.?[0-9]*$")) {
                return change;
            }
            return null;
        };

        TextField secondField = new TextField();
        secondField.setTextFormatter(new TextFormatter<>(doubleFilter));
        secondField.setPromptText("Поле 2");

        Button skipBtn = new Button("Кнопка (Tab пропустить)");
        skipBtn.setFocusTraversable(false);

        Button normalBtn = new Button("Звичайна кнопка");

        VBox root = new VBox(12, infoLabel, firstField, secondField, skipBtn, normalBtn);
        root.setPadding(new Insets(20));

        primaryStage.setScene(new Scene(root, 350, 230));
        primaryStage.show();

        // Примусове встановлення фокусу при відкритті вікна
        firstField.requestFocus();
    }
}