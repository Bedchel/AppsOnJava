package com.example.appsonjava.L4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainFrameApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        BorderPane root = new BorderPane();

        HBox title = new HBox();
        title.setStyle("-fx-background-color: #4d4d4d; ");


        Label titleLabel = new Label("Система управління проектами");
        titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 15px; -fx-text-fill: #ffffff");
        title.getChildren().add(titleLabel);

        VBox sidebar = new VBox();
        sidebar.setPadding(new Insets(0, 0, 5, 0));
        sidebar.setSpacing(5);
        sidebar.setStyle("-fx-border-color: #000000; ");

        createButton("Profile", sidebar);
        createButton("Projects", sidebar);
        createButton("Report", sidebar);
        createButton("Settings", sidebar);

        GridPane registration = new GridPane();
        registration.setPadding(new Insets(5));

        createLabelAndTextField("Name: ", registration, 0);
        createLabelAndTextField("Second name: ", registration, 1);
        createLabelAndTextField("Email: ", registration, 2);
        createLabelAndTextField("Job position: ", registration, 3);

        HBox version = new HBox();
        version.setStyle("-fx-border-color: #000000; ");
        version.setPadding(new Insets(0, 5, 0, 5));
        Label status = new Label("Status: Active, no-answer");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label versionLabel = new Label("Version: Alfa 0.0.01");

        version.getChildren().addAll(status, spacer, versionLabel);

        root.setTop(title);
        root.setLeft(sidebar);
        root.setCenter(registration);
        root.setBottom(version);


        Scene scene = new Scene(root, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void createButton(String name, VBox vbox) {
        Button button = new Button(name);
        button.setMaxWidth(Double.MAX_VALUE);
        vbox.getChildren().add(button);
    }

    private void createLabelAndTextField(String label, GridPane columns, int rowColumnIndex) {
        Label labelObject = new Label(label);
        TextField textField = new TextField();
        GridPane.setHgrow(textField, Priority.ALWAYS);
        columns.add(labelObject, 0, rowColumnIndex);
        columns.add(textField, 1, rowColumnIndex);
    }
}
