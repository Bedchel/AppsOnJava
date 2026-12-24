package com.example.appsonjava.L7;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TargetSourceConsumeExample_part3 extends Application {

    @Override
    public void start(Stage primaryStage) {
        CheckBox blockInFilter = new CheckBox("Викликати consume() у Filter батьківського VBox");
        CheckBox stopBubblingInBtn = new CheckBox("Викликати consume() у Handler кнопки");

        Button btn = new Button("Клікни");
        VBox container = new VBox(12, blockInFilter, stopBubblingInBtn, btn);
        container.setPadding(new Insets(20));

        // EventFilter (Capturing) — getTarget() vs getSource()
        container.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            System.out.println("\n[Filter на VBox]");
            System.out.println("getSource() (поточний вузол): " + e.getSource().getClass().getSimpleName());
            System.out.println("getTarget() (первинна ціль):  " + e.getTarget().getClass().getSimpleName());

            // Підйом вгору по getParent(), якщо клікнули по внутрішньому LabeledText
            Button clickedBtn = findParentButton(e.getTarget());
            if (clickedBtn != null) {
                System.out.println("Знайдено Button ('" + clickedBtn.getText() + "')");
            }

            if (blockInFilter.isSelected()) {
                e.consume();
                System.out.println("consume() у Filter! isConsumed() = " + e.isConsumed() + " (подія НЕ дійде до кнопки)");
            }
        });

        // Кілька обробників на одному вузлі, Bubbling
        btn.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            System.out.println("[Handler №1 на Button] Виконався. Source=" + e.getSource().getClass().getSimpleName()
                    + ", Target=" + e.getTarget().getClass().getSimpleName());

            if (stopBubblingInBtn.isSelected()) {
                e.consume();
                System.out.println("consume() у Handler №1. Подія НЕ спливе до VBox, але Handler №2 на цій же кнопці спрацює:");
            }
        });

        // Другий обробник на тій самій кнопці — виконається
        btn.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            System.out.println("[Handler №2 на Button] Все одно виконався! isConsumed() = " + e.isConsumed());
        });

        //EventHandler (Bubbling)
        container.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            System.out.println("[Handler на VBox] Подія спливла до контейнера! Source="
                    + e.getSource().getClass().getSimpleName());
        });

        primaryStage.setScene(new Scene(container, 430, 200));
        primaryStage.show();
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
