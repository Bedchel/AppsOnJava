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
        TextField howFar = new TextField();
        HBox.setHgrow(howFar, Priority.ALWAYS);

        Label resultLabel = new Label();
        HBox.setHgrow(resultLabel, Priority.ALWAYS);
        Button calculate = new Button("Calculate");
        HBox.setHgrow(calculate, Priority.ALWAYS);
        Button clear = new Button("Clear");
        HBox.setHgrow(clear, Priority.ALWAYS);

        ToggleGroup tarif = new ToggleGroup();
        createButton("Стандарт (х1.0)", tarif, 1, true);



        clear.setOnAction(e -> {
            weight.setText("");
            howFar.setText("");
           // checkBox.setSelected(false);
           // checkBox.setIndeterminate(false);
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
                double weightEnd = Double.parseDouble(messageWeight);
                double howFarEnd = Double.parseDouble(messageHowFar);
                if (weightEnd < 0 | howFarEnd < 0) {
                    resultLabel.setText("Не може бути від'ємний рядок");
                    resultLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red; -fx-font-size: 18px; -fx-font-family: 'Times New Roman'");
                    return;
                }
            } catch (NumberFormatException ex) {
                resultLabel.setText("Error: Ви ввели літери замість чисел");
                resultLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red; -fx-font-size: 18px; -fx-font-family: 'Times New Roman'");
            }
        });

        GridPane gridPane = new GridPane();
        ColumnConstraints column1 = new ColumnConstraints(100, 150, 168);
        column1.setHalignment(HPos.CENTER);
        column1.setHgrow(Priority.ALWAYS);
        ColumnConstraints column2 = new ColumnConstraints(100, 150, 168);
        column2.setHalignment(HPos.CENTER);
        column2.setHgrow(Priority.ALWAYS);
        gridPane.getColumnConstraints().addAll(column1, column2);
        HBox.setHgrow(gridPane, Priority.ALWAYS);

        gridPane.add(weight, 0, 0);
        gridPane.add(howFar, 1, 0);
        gridPane.add(calculate, 0, 1);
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