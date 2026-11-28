package com.example.appsonjava.L3;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import javax.swing.*;


public class L3MainTaskMediaPlayerShellApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        VBox root = new VBox();

        HBox mainPart = new HBox();
        StackPane videoPlayer = new StackPane();
        HBox.setHgrow(videoPlayer, Priority.ALWAYS);
        videoPlayer.setStyle("-fx-background-color: #403f3f;");


        //Music Info and Name
        Label musicName = new Label("FLAC 24-bit / 96kHz");

        musicName.setStyle("-fx-text-fill: white;");
        StackPane.setAlignment(musicName, Pos.TOP_RIGHT);
        StackPane.setMargin(musicName, new Insets(10));

        Rectangle musicInfo = new Rectangle(200, 200);
        Label textMusicInfo = new Label("Haha");

        StackPane.setAlignment(textMusicInfo, Pos.CENTER);
        textMusicInfo.setTextFill(Color.WHEAT);
        textMusicInfo.setStyle("-fx-font-size: 30; -fx-font-weight: bold;");

        StackPane allMusicInfo = new StackPane(musicInfo, textMusicInfo);
        allMusicInfo.setAlignment(Pos.CENTER);

        StackPane.setAlignment(musicInfo, Pos.CENTER);
        musicInfo.setFill(Color.RED);
        videoPlayer.getChildren().addAll(musicName, allMusicInfo);

        //Sidebar at Music Info
        VBox sideBar = new VBox();
        sideBar.prefWidth(200);
        sideBar.maxWidth(200);
        Label title = new Label("Favorite");
        title.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");

        Button list1 = new Button("Rock music");
        list1.setMaxWidth(Double.MAX_VALUE);
        Button list2 = new Button("Sleeping");
        list2.setMaxWidth(Double.MAX_VALUE);
        Button list3 = new Button("Slow");
        list3.setMaxWidth(Double.MAX_VALUE);
        Button list4 = new Button("For edits");
        list4.setMaxWidth(Double.MAX_VALUE);

        sideBar.getChildren().addAll(title, list1, list2, list3, list4);
        StackPane.setMargin(sideBar, new Insets(12));

        mainPart.getChildren().addAll(videoPlayer, sideBar);
        VBox.setVgrow(mainPart, Priority.ALWAYS);

        HBox controlPanel = new HBox();
        controlPanel.setAlignment(Pos.BOTTOM_LEFT);
        controlPanel.setMaxHeight(64);

        Button back = new Button("Back");
        Button playStop = new Button("Play/Stop");
        Button next = new Button("Next");

        Slider sound = new Slider();
        sound.setMaxWidth(Double.MAX_VALUE);
        sound.setMin(0);
        sound.setMax(100);
        sound.setValue(100);

        Label soundLabel = new Label("Sound:" + sound.getValue());
        sound.valueProperty().addListener((observable, oldValue, newValue) -> {soundLabel.setText("Sound: " + Math.round(Float.parseFloat(newValue.toString())));});

        controlPanel.getChildren().addAll(musicName, back, playStop, next, sound, soundLabel);
        root.getChildren().addAll(mainPart, controlPanel);

        Scene scene = new Scene(root, 550, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
