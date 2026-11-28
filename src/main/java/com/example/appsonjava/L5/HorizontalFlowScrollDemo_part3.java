package com.example.appsonjava.L5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class HorizontalFlowScrollDemo_part3 extends Application {
    @Override
    public void start(Stage primaryStage) {
        ScrollPane scrollPane = new ScrollPane();

        FlowPane flowPane = new FlowPane(Orientation.HORIZONTAL);
        flowPane.setHgap(10);
        flowPane.setVgap(10);
        flowPane.setPadding(new Insets(10));

        for (int i = 1; i <= 25; i++) {
            flowPane.getChildren().add(new Button("Кнопка " + i));
        }

        scrollPane.setFitToWidth(true);

        scrollPane.setContent(flowPane);

        Scene scene = new Scene(scrollPane, 350, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}