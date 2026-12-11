package com.example.appsonjava.L5;

import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class L5HardTask extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        HBox hBoxProject = new HBox();
        Label projectLabel = new Label("Project");
        hBoxProject.getChildren().add(projectLabel);

        TitledPane titledPaneProject = new TitledPane("Project", hBoxProject);


        HBox hBoxStructure = new HBox();
        Label structureLabel = new Label("Structure");
        hBoxStructure.getChildren().add(structureLabel);

        TitledPane titledPaneStructure = new TitledPane("Structure", hBoxStructure);

        HBox hBoxParameterPlugin = new HBox();
        Label parameterPluginLabel = new Label("Parameter Plugin");
        hBoxParameterPlugin.getChildren().add(parameterPluginLabel);

        TitledPane titledPaneParameterPlugin = new TitledPane("Parameters Plugin", hBoxParameterPlugin);


        Accordion accordionNavigation = new Accordion(titledPaneProject, titledPaneStructure, titledPaneParameterPlugin);

        titledPaneProject.setExpanded(true); // doesn't work
        accordionNavigation.setExpandedPane(titledPaneProject);

        TextArea textAreaCodeRefactor = new TextArea("Code Refactor");

        VBox console = new VBox();
        Label consoleLabel = new Label("Console");
        TextField textFieldCodeRefactor = new TextField();
        console.getChildren().addAll(consoleLabel, textFieldCodeRefactor);

        SplitPane smallSplitpane = new SplitPane(textAreaCodeRefactor, console);
        smallSplitpane.setOrientation(Orientation.VERTICAL);
        smallSplitpane.setDividerPositions(0.72);

        SplitPane bigSplitPane = new SplitPane(accordionNavigation, smallSplitpane);
        bigSplitPane.setDividerPositions(0.28);
        SplitPane.setResizableWithParent(accordionNavigation, false);

        Scene scene = new Scene(bigSplitPane, 300, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
