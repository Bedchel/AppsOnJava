package com.example.appsonjava.L5;
import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class FlowPaneCheck_part1 extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        FlowPane flowPane = new FlowPane();
        // Орієнтація потоку
        //flowPane.setOrientation(Orientation.HORIZONTAL); // by default
        //flowPane.setOrientation(Orientation.VERTICAL);

        // Міжелементні проміжки
        flowPane.setHgap(10);
        flowPane.setVgap(10);

        // Вирівнювання
        //flowPane.setAlignment(Pos.CENTER);
        //flowPane.setRowValignment(HPos.CENTER); // VPos -- only in Orientation.HORIZONTAL, HPos -- Vertical
        //flowPane.setColumnHalignment(HPos.CENTER);

        Button button1 = new Button("Submit");
        Button button2 = new Button("Cancel");
        Button button3 = new Button("Reset");
        Button button4 = new Button("Back");
        Button button5 = new Button("Exit");
        Button button6 = new Button("Back");
        Button button7 = new Button("Back");
        Button button8 = new Button("Backgghfhjgfjhfhfhjhjffjh");
        flowPane.getChildren().addAll(button1,button2,button3,button4,button5,button6,button7, button8);

        Scene scene = new Scene(flowPane,320,240);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}