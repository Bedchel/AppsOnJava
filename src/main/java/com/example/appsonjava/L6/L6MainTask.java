package com.example.appsonjava.L6;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;


public class L6MainTask extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        TextField weight = new TextField();
        HBox.setHgrow(weight, Priority.ALWAYS);
        weight.setPromptText("Weight");
        TextField howFar = new TextField();
        HBox.setHgrow(howFar, Priority.ALWAYS);
        howFar.setPromptText("How far away");

        Label resultLabel = new Label();
        HBox.setHgrow(resultLabel, Priority.ALWAYS);
        Button calculate = new Button("Calculate");
        HBox.setHgrow(calculate, Priority.ALWAYS);
        Button clear = new Button("Clear");
        HBox.setHgrow(clear, Priority.ALWAYS);

        ToggleGroup tarif = new ToggleGroup();
        RadioButton standard = createButton("Стандарт (x1.0)", tarif, 1.0, true);
        RadioButton express = createButton("Експрес (x1.5)", tarif, 1.5, false);
        RadioButton courier = createButton("Кур'єр до дверей (x2.0)", tarif, 2.0, false);


        CheckBox easilyBreakable = new CheckBox("Крихкий вантаж (+50 грн)");
        CheckBox safe = new CheckBox("Страхування (+10% до суми)");

        clear.setOnAction(e -> {
            weight.clear();
            howFar.clear();
            tarif.selectToggle(standard);
            weight.requestFocus();
            easilyBreakable.setSelected(false);
            safe.setSelected(false);
            resultLabel.setText("Форму очищено!");
        });

        calculate.setOnAction(event -> {
            String messageWeight = weight.getText().trim().replace(",", ".");
            String messageHowFar = howFar.getText().trim().replace(",", ".");
            if (messageWeight.isEmpty() | messageHowFar.isEmpty()) {
                resultLabel.setText("Не може бути пустим рядок");
                resultLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red; -fx-font-size: 18px; -fx-font-family: 'Times New Roman'");
                return;
            }

            try {
                Toggle selected = tarif.getSelectedToggle();

                double weightEnd = Double.parseDouble(messageWeight);
                double howFarEnd = Double.parseDouble(messageHowFar);

                double price = (weightEnd * 15 + howFarEnd * 0.5) * (double) selected.getUserData();

                if (weightEnd < 0 | howFarEnd < 0) {
                    resultLabel.setText("Не може бути від'ємний рядок");
                    resultLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red; -fx-font-size: 18px; -fx-font-family: 'Times New Roman'");
                    return;
                }

                if (easilyBreakable.isSelected()) {
                    price += 50;
                }
                if (safe.isSelected()) {
                    price *= 1.1;
                }
                resultLabel.setText(String.valueOf(price));

            } catch (NumberFormatException ex) {
                resultLabel.setText("Error: Ви ввели літери замість чисел");
                resultLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red; -fx-font-size: 18px; -fx-font-family: 'Times New Roman'");
            }
        });

        GridPane gridPane = new GridPane();
        gridPane.setGridLinesVisible(true);

        ColumnConstraints column1 = new ColumnConstraints(100, 170, 200);
        column1.setHalignment(HPos.CENTER);
        column1.setHgrow(Priority.ALWAYS);

        ColumnConstraints column2 = new ColumnConstraints(100, 170, 200);
        column2.setHalignment(HPos.CENTER);
        column2.setHgrow(Priority.ALWAYS);

        gridPane.getColumnConstraints().addAll(column1, column2);
        HBox.setHgrow(gridPane, Priority.ALWAYS);

        gridPane.add(weight, 0, 0);
        gridPane.add(howFar, 1, 0);
        gridPane.add(calculate, 0, 1);
        gridPane.add(clear, 1, 1);

        gridPane.add(standard, 0, 2);
        gridPane.add(express, 0, 3);
        gridPane.add(courier, 0, 4);

        gridPane.add(easilyBreakable, 1, 2);
        gridPane.add(safe, 1, 3);

        gridPane.add(resultLabel, 0, 5, 2, 1);

        VBox root = new VBox();
        HBox.setHgrow(root, Priority.ALWAYS);
        root.getChildren().addAll(gridPane);

        Scene scene = new Scene(root, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Currency Exchange");
        primaryStage.show();
    }

    public RadioButton createButton(String text, ToggleGroup group, double multiply, boolean isSelected) {
        RadioButton radioButton = new RadioButton(text);
        radioButton.setToggleGroup(group);
        radioButton.setUserData(multiply);
        radioButton.setSelected(isSelected);
        return radioButton;
    }

}