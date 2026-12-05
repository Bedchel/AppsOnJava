package com.example.appsonjava.L5;

import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class SplitPaneCheck_part5 extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        SplitPane splitPane = new SplitPane();
        splitPane.setOrientation(Orientation.VERTICAL);

        String[] colors = {"#ffcdd2", "#c8e6c9", "#bbdefb", "#fff9c4"};

        for (int i = 0; i < 4; i++) {
            StackPane pane = new StackPane(new Label("Блок №" + (i + 1)));
            pane.setStyle("-fx-background-color: " + colors[i] + ";");
            pane.setMinHeight(35);
            splitPane.getItems().add(pane);
        }

        // 20% + 30% + 30% = 80%
        // 100% - 80% = 20%
        // Number of params: N_of_blocks - 1
        splitPane.setDividerPositions(0.20, 0.10, 0.80);

        // При зміні висоти вікна він не буде розтягуватися
        SplitPane.setResizableWithParent(splitPane.getItems().get(0), false);

        Scene scene = new Scene(splitPane, 500, 350);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
