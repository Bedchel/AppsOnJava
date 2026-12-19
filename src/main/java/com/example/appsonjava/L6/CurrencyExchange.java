package com.example.appsonjava.L6;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.math.BigDecimal;

public class CurrencyExchange extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Label title = new Label("Currency Exchange");
        title.setStyle("-fx-font-weight: bold");

        Label firstPartInfo = new Label("Введіть суму: ");
        TextField value = new TextField();
        value.setPromptText("Введіть суму, реальне число:");
        HBox.setHgrow(value, Priority.ALWAYS);
        HBox writingValue = new HBox(firstPartInfo, value);
        writingValue.setSpacing(5);

        ToggleGroup exchangeGroup = new ToggleGroup();

        RadioButton dollarToUAH = createButton("$ -> Uah (43.0)", exchangeGroup, 43.0, true);
        RadioButton UAHToDollar = createButton("uah -> $(0.232558139534884)", exchangeGroup, (double) 1 / 43, false);
        RadioButton euroToUAH = createButton("Э -> Uah (40.0)", exchangeGroup, 40.0, false);
        RadioButton UAHToEuro = createButton("Uah -> Э (0.025)", exchangeGroup, 0.025, false);

        VBox exchangeButtons = new VBox(5, dollarToUAH, UAHToDollar, euroToUAH, UAHToEuro);
        exchangeButtons.setStyle("-fx-border-color: #000000;");

        VBox root = new VBox(5);
        root.getChildren().addAll(title, writingValue, exchangeButtons);
        root.setAlignment(Pos.TOP_CENTER);

        CheckBox includeCommission = new CheckBox("Включить комісію в обрахунок? (7%)");

        Button submitButton = new Button("Конвертувати");

        HBox submitButtons = new HBox(includeCommission, submitButton);
        submitButtons.setSpacing(5);

        VBox result = new VBox(5);
        Label resultLabel = new Label();
        result.getChildren().addAll(resultLabel);
        TitledPane resultTitledPane = new TitledPane("Результат: ", result);
        resultTitledPane.setCollapsible(false);

        submitButton.setOnAction(event -> {
            String message = value.getText().trim().replace(",", ".");
            if (message.isEmpty()) {
                resultLabel.setText("Не може бути пустим рядок");
                result.setStyle("-fx-font-weight: bold; -fx-text-fill: red; -fx-font-size: 18px; -fx-font-family: 'Times New Roman'");
                return;
            }

            try {
                double price = Double.parseDouble(message);
                if (price < 0) {
                    resultLabel.setText("Не може бути від'ємний рядок");
                    result.setStyle("-fx-font-weight: bold; -fx-text-fill: red; -fx-font-size: 18px; -fx-font-family: 'Times New Roman'");
                    return;
                }

                Toggle selected = exchangeGroup.getSelectedToggle();
                if (selected == null) {
                    resultLabel.setText("Виберіть конвертацію");
                    result.setStyle("-fx-font-weight: bold; -fx-text-fill: red; -fx-font-size: 18px; -fx-font-family: 'Times New Roman'");
                    return;
                }

                double rate = (double) selected.getUserData();
                double resultConvert = price * rate;

                if (includeCommission.isSelected()) {
                    double commission = resultConvert * 0.07;
                    resultConvert -= commission;
                }
                resultLabel.setText("result: " + resultConvert);
                result.setStyle("-fx-font-weight: bold; -fx-text-fill: red; -fx-font-size: 18px; -fx-font-family: 'Times New Roman'");

            } catch (NumberFormatException ex) {
                resultLabel.setText("Error: Ви ввели літери замість чисел");
                result.setStyle("-fx-font-weight: bold; -fx-text-fill: red; -fx-font-size: 18px; -fx-font-family: 'Times New Roman'");
            }

    });


        root.getChildren().

    addAll(submitButtons, resultTitledPane);

    Scene scene = new Scene(root, 480, 480);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Currency Exchange");
        primaryStage.show();
}

    public RadioButton createButton(String text, ToggleGroup group, double value, boolean isSelected) {
        RadioButton radioButton = new RadioButton(text);
        radioButton.setToggleGroup(group);
        radioButton.setUserData(value);
        radioButton.setSelected(isSelected);
        return radioButton;
    }

}
