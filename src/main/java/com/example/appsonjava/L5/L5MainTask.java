package com.example.appsonjava.L5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class L5MainTask extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        TilePane tilePane = new TilePane();
        tilePane.setPadding(new Insets(12));
        tilePane.setPrefTileHeight(110);
        tilePane.setPrefTileWidth(160);

        tilePane.getChildren().addAll(createTileCard("aaaa", "bbbbbbbbb"));
        tilePane.getChildren().addAll(createTileCard("First or second", "bbbbbbbbb"));
        tilePane.getChildren().addAll(createTileCard("Second or third", "bbbbbbbbb"));
        tilePane.getChildren().addAll(createTileCard("Third or fourth", "bbbbbbbbb"));
        tilePane.getChildren().addAll(createTileCard("Fourth of fifth", "bbbbbbbbb"));
        tilePane.getChildren().addAll(createTileCard("Fifth or sixth", "bbbbbbbbb"));
        tilePane.getChildren().addAll(createTileCard("Sixth or seventh", "bbbbbbbbb"));
        tilePane.getChildren().addAll(createTileCard("Seventh or eighth", "bbbbbbbbb"));


        ScrollPane scrollpane = new ScrollPane(tilePane);
        scrollpane.setFitToWidth(true);

        Scene scene = new Scene(scrollpane, 300, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public VBox createTileCard(String title, String status) {
        VBox vBox = new VBox();
        vBox.setStyle("-fx-border-color: #000000");
        vBox.setAlignment(Pos.CENTER);
        vBox.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Label name = new Label(title);
        Label statusLabel = new Label(status);
        statusLabel.setWrapText(true);
        Button openButton = new Button("Open");
        vBox.getChildren().addAll(name, statusLabel, openButton);

        return vBox;
    }
}
