package com.example.appsonjava.L7;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.w3c.dom.Text;

import java.time.LocalDate;
import java.time.LocalDateTime;


public class L7AntSpamButton extends Application {
    public static final int COOLDOWN = 2;
    @Override
    public void start(Stage primaryStage) throws Exception {

        TextField promptText = new TextField();
        HBox.setHgrow(promptText, Priority.ALWAYS);

        Button submit = new Button("Submit");

        Button save = new Button("Save");

        Button clear = new Button("Clear");

        HBox text = new HBox();
        text.getChildren().add(promptText);
        HBox.setHgrow(text, Priority.ALWAYS);

        TextArea area = new TextArea();
        area.setEditable(false);
        VBox.setVgrow(area, Priority.ALWAYS);
        area.setPrefRowCount(10);

        HBox containerButtons = new HBox(5, submit, save, clear);

        VBox root = new VBox(5, text, containerButtons, area);
        root.setPadding(new Insets(12));

        submit.setOnAction(event -> {
            String message = promptText.getText();
            addTextToTextArea(area, message);
        });

        save.setOnAction(event -> {
            addTextToTextArea(area,"Saved");
        });
        clear.setOnAction(event -> {
            promptText.clear();
            addTextToTextArea(area,"Cleared");
        });

        Scene scene = new Scene(root, 500, 480);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Anti Spam");
        primaryStage.show();
    }

    private void addTextToTextArea(TextArea area, String promptText) {
        String time = LocalDateTime.now().toString();
        area.appendText("[" + time + "]" + promptText + "/n");
    }

    private Button findParentButton(Object target) {
        if (!(target instanceof Node node)) return null;
        while (node != null) {
            if (node instanceof Button b) return b;
            node = node.getParent();
        }
        return null;
    }
}
