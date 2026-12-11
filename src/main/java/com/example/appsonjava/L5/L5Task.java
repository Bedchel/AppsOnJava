package com.example.appsonjava.L5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class L5Task extends Application {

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

        VBox styleVbox = new VBox(10, new CheckBox("Dark"), new CheckBox("Light"));
        styleVbox.setPadding(new Insets(12));

        TitledPane titledPaneSound = new TitledPane("Sound", soundHbox);
        TitledPane titledPaneLanguage = new TitledPane("Language", languageVbox);
        TitledPane titledPaneStyle = new TitledPane("Style", styleVbox);

        Accordion settingsAccordion = new Accordion(titledPaneLanguage, titledPaneStyle, titledPaneSound);
        FlowPane mainPart = new FlowPane(10, 10);
        mainPart.setPadding(new Insets(12));

        String[][] info = {
                {"Title1", "description1"},
                {"Title2", "description2"},
                {"Title3", "description3"},
                {"Title1", "description1"},
                {"Title2", "description2"},
                {"Title3", "description3"},
                {"Title1", "description1"},
                {"Title2", "description2"},
                {"Title3", "description3"},
                {"Title1", "description1"},
                {"Title2", "description2"},
                {"Title3", "description3"},
                {"Title1", "description1"},
                {"Title2", "description2"},
                {"Title3", "description3"},
                {"Title1", "description1"},
                {"Title2", "description2"},
                {"Title3", "description3"},
                {"Title1", "description1"},
                {"Title2", "description2"},
                {"Title3", "description3"},
                {"Title1", "description1"},
                {"Title2", "description2"},
                {"Title3", "description3"}
        };

        for (String[] row : info) {
            mainPart.getChildren().addAll(createTileCard(row[0], row[1]));
        }

        ScrollPane scrollPaneMainPart = new ScrollPane(mainPart);
        scrollPaneMainPart.setFitToWidth(true);

        SplitPane allParts = new SplitPane(settingsAccordion, scrollPaneMainPart);
        allParts.setDividerPositions(0.3);
        SplitPane.setResizableWithParent(settingsAccordion, false);

        Scene scene = new Scene(allParts, 300, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public VBox createTileCard(String title, String status) {
        VBox card = new VBox();
        card.setStyle("-fx-border-color: #000000");
        Label name = new Label(title);
        name.setStyle("-fx-font-size: bold");
        Label description = new Label("Description: " + status);

        card.getChildren().addAll(name, description);
        return card;
    }
}
