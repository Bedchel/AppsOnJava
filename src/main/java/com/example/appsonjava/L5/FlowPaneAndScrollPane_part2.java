package com.example.appsonjava.L5;
import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;


public class FlowPaneAndScrollPane_part2 extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        ScrollPane scrollPane = new ScrollPane();

        FlowPane flowPane = new FlowPane();
        flowPane.setHgap(10);
        flowPane.setVgap(10);
        Button button1 = new Button("Submit");
        Button button2 = new Button("Cancel");
        Button button3 = new Button("Reset");
        Button button4 = new Button("Back");
        Button button5 = new Button("Exit");
        Button button6 = new Button("Back");
        Button button7 = new Button("Back");
        Button button8 = new Button("Backgghfhjgfjhfhfhjhjffjh");
        flowPane.getChildren().addAll(button1,button2,button3,button4,button5,button6,button7, button8);

        flowPane.setOrientation(Orientation.VERTICAL);
        flowPane.setColumnHalignment(HPos.CENTER);
        flowPane.setAlignment(Pos.CENTER);

        flowPane.setStyle("-fx-background-color: #ca6262;");

        scrollPane.setFitToWidth(true);
        scrollPane.setContent(flowPane);

        Scene scene = new Scene(scrollPane, 320, 240);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}