package com.example.appsonjava.L6;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class L6Hard extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {

        TextField clientName = new TextField();

        ToggleGroup size = new ToggleGroup();

        RadioButton small = new RadioButton("Small - 150");
        small.setUserData(150);
        small.setToggleGroup(size);
        RadioButton medium = new RadioButton("Medium - 220");
        medium.setUserData(220);
        medium.setToggleGroup(size);
        RadioButton large = new RadioButton("Large - 290");
        large.setUserData(290);
        large.setToggleGroup(size);

        VBox sizeBox = new VBox(10);
        sizeBox.getChildren().addAll(small, medium, large);

        VBox ingredientsList = new VBox();
        ingredientsList.getChildren().addAll(createCheckBox("Carrot"), createCheckBox("Cucumber")
                , createCheckBox("Sugar"), createCheckBox("Good air"));

        TitledPane choosing = new TitledPane("Choose", sizeBox);
        choosing.setCollapsible(false);
        TitledPane choosing2 = new TitledPane("Choose ingredients:", ingredientsList);
        choosing2.setCollapsible(false);

        VBox chosenList = new VBox(choosing, choosing2);

        TextArea check = new TextArea();
        VBox.setVgrow(check, Priority.ALWAYS);
        check.setEditable(false);
        check.setFont(Font.font("Monospaced", 10));

        Button createCheck = new Button("Create check");


        VBox checkList = new VBox(check, createCheck);

        SplitPane root = new SplitPane(chosenList,  checkList);
        root.setDividerPositions(0.4);

        Scene scene = new Scene(root, 500, 480);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Buy list");
        primaryStage.show();
    }

    public CheckBox createCheckBox(String text) {
        CheckBox checkBox = new CheckBox();
        checkBox.setText(text + " (+35)");

        return checkBox;
    }
}
