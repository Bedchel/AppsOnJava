package com.example.appsonjava.L7;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EventDispatchChainExample_part2 extends Application {

    @Override
    public void start(Stage primaryStage) {
        CheckBox blockAtFormCheck = new CheckBox("Перехопити подію (e.consume())");
        Label hintLabel = new Label("Клікнути:");

        Button button = new Button("(Target)");

        VBox formVBox = new VBox(10, button);
        formVBox.setPadding(new Insets(15));
        formVBox.setStyle("-fx-border-color: #2b579a; -fx-background-color: #eef4fc;");

        VBox rootVBox = new VBox(12, hintLabel, blockAtFormCheck, formVBox);
        rootVBox.setPadding(new Insets(15));

        Scene scene = new Scene(rootVBox, 420, 220);

        // CAPTURING (Event Filters) — рух ЗГОРИ ДОНИЗ (Stage -> Button)
        primaryStage.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            System.out.println("\nНОВИЙ КЛІК");
            System.out.println("1. [Filter  ↓] Stage");
        });
        scene.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> System.out.println("2. [Filter  ↓] Scene"));
        rootVBox.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> System.out.println("3. [Filter  ↓] Root (VBox)"));
        formVBox.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            System.out.println("4. [Filter  ↓] Form (VBox)");
            if (blockAtFormCheck.isSelected()) {
                System.out.println("   Подію зупинено на фазі Capturing у Form! Кнопка її не отримає.");
                e.consume(); // Зупиняє подальший рух події ланцюжком
            }
        });
        button.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> System.out.println("5. [Filter  ↓] Button (Target)"));

        // BUBBLING (Event Handlers) — рух ЗНИЗУ ВГОРУ (Button -> Stage)
        button.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> System.out.println("6. [Handler ↑] Button (Target)"));
        formVBox.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> System.out.println("7. [Handler ↑] Form (VBox)"));
        rootVBox.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> System.out.println("8. [Handler ↑] Root (VBox)"));
        scene.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> System.out.println("9. [Handler ↑] Scene"));
        primaryStage.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> System.out.println("10. [Handler ↑] Stage"));

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
