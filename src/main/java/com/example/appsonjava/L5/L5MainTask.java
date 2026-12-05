package com.example.appsonjava.L5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class L5MainTask extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        HBox soundHbox = new HBox(10);
        Slider soundSlider = new Slider();
        soundSlider.setMin(0);
        soundSlider.setMax(100);

        Label soundLabel = new Label("Sound: " + soundSlider.getValue());

        soundSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            soundLabel.setText("Sound: " + Math.round(Float.parseFloat(newValue.toString())));
        });
        soundHbox.getChildren().addAll(soundSlider, soundLabel);

        VBox languageVbox = new VBox(10, new CheckBox("UA"), new CheckBox("EN"));
        languageVbox.setPadding(new Insets(12));


        TitledPane titledPaneSound = new TitledPane("Sound", soundHbox);

        TitledPane titledPaneLanguage = new TitledPane("Language", soundHbox);
        TitledPane titledPaneStyle = new TitledPane("Style", soundHbox);


        Scene scene = new Scene(titledPaneSound, 300, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
