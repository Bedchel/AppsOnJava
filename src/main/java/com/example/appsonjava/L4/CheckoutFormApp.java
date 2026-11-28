package com.example.appsonjava.L4;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CheckoutFormApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        GridPane grid = new GridPane();
        ColumnConstraints column1 = new ColumnConstraints(100, 100, 168);
        column1.setHalignment(HPos.LEFT);
        column1.setPercentWidth(30);

        ColumnConstraints column2 = new ColumnConstraints(100, 100, 168);
        column2.setPercentWidth(70);

        grid.getColumnConstraints().addAll(column1, column2);
        grid.setGridLinesVisible(true);

        createRows("Apple", grid, 3);
        createRows("IPhone", grid, 2);

        Label address = new Label("Address");
        address.setStyle("-fx-font-weight: bold");
        GridPane.setHalignment(address, HPos.CENTER);
        grid.add(address, 0, 0);
        TextArea addressTF = new TextArea();
        addressTF.setPrefRowCount(2);
        addressTF.setPromptText("Address");
        grid.add(addressTF, 1, 0);
        GridPane.setRowSpan(addressTF, 2);
        GridPane.setRowSpan(address, 2);

        createButton("Clear", grid, 5);
        createButton("Take", grid, 5);

        Scene scene = new Scene(grid, 500, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void createRows(String name, GridPane grid, int rowIndex) {
        Label nameLabel = new Label(name);
        nameLabel.setStyle("-fx-font-weight: bold ");
        GridPane.setHalignment(nameLabel, HPos.CENTER);
        grid.add(nameLabel, 0, rowIndex);
        TextField nameTF = new TextField();
        nameTF.setPromptText(name);
        grid.add(nameTF, 1, rowIndex);
    }

    private void createButton(String name, GridPane gridPane, int rowIndex) {
        Button button = new Button(name);
        GridPane.setColumnSpan(button, 2);
        button.setAlignment(Pos.CENTER_RIGHT);
        gridPane.add(button, 1, rowIndex);
    }
}
