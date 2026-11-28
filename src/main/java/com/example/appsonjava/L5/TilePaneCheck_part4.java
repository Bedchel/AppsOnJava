package com.example.appsonjava.L5;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

public class TilePaneCheck_part4 extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {

        TilePane tilePane = new TilePane();
        tilePane.setHgap(10);
        tilePane.setVgap(10);

        Button button1 = new Button("Submit");
        Button button2 = new Button("Cancel");
        Button button3 = new Button("Reset");
        Button button4 = new Button("Back");
        Button button5 = new Button("Exit");
        Button button6 = new Button("Back");
        Button button7 = new Button("Back");
        Button button8 = new Button("Backgghfhjgfjhfhfhjhjffjh");
        tilePane.getChildren().addAll(button1,button2,button3,button4,button5,button6,button7, button8);

//        for (Button btn : new Button[]{button1, button2, button3, button4, button5, button6, button7, button8}) {
//            btn.setMaxWidth(Double.MAX_VALUE);
//        }

//        tilePane.setPrefTileWidth(button6.getWidth());
//        tilePane.setHgap(100);
//
//        tilePane.setPrefTileHeight(button7.getHeight());

        tilePane.setTileAlignment(Pos.BOTTOM_LEFT);
        TilePane.setAlignment(button1, Pos.CENTER);

        Scene scene = new Scene(tilePane, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}