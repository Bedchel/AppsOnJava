package com.example.appsonjava.L6;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class UIControls_part1 extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label statusLabel = new Label("Статус: очікування дій...");
        statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #005a9e;");

        // Label
        Label titleLabel = new Label();
        // Літера після "_" переносить
        titleLabel.setText("_Логін (натисніть Alt+Л для фокусу на поле нижче, а також тут працює перенесення довгого тексту):");
        titleLabel.setGraphic(new Circle(6, Color.DODGERBLUE)); // Графіка (Node)
        titleLabel.setWrapText(true); // Перенесення рядків
        titleLabel.setMnemonicParsing(true); // Мнемоніка (_Л -> Alt+Л)

        // TextField
        TextField loginField = new TextField();
        loginField.setPromptText("Введіть логін та натисніть Enter...");
        loginField.setEditable(true); // Можна змінити на false для блокування вводу
        titleLabel.setLabelFor(loginField); // Прив'язка мнемоніки Label до TextField

        loginField.setOnAction(e -> {
            statusLabel.setText("TextField (Enter): введено '" + loginField.getText() + "'");
        });

        // PasswordField
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Введіть пароль (копіювання заблоковано)...");

        passwordField.setOnAction(e -> {
            statusLabel.setText("PasswordField (Enter): довжина пароля = " + passwordField.getText().length());
        });

        // CheckBox
        CheckBox checkBox = new CheckBox("Погоджуюсь з умовами (3 стани)");
        checkBox.setAllowIndeterminate(true); // Дозволяє 3-й стан (невизначений, "-")
        checkBox.setSelected(false); // Початковий стан

        checkBox.setOnAction(e -> {
            if (checkBox.isIndeterminate()) {
                statusLabel.setText("CheckBox: стан НЕВИЗНАЧЕНИЙ (indeterminate)");
            } else {
                statusLabel.setText("CheckBox: вибрано = " + checkBox.isSelected());
            }
        });

        // RadioButton + ToggleGroup (єдиний вибір)
        ToggleGroup roleGroup = new ToggleGroup();

        RadioButton rbUser = new RadioButton("Користувач");
        rbUser.setToggleGroup(roleGroup);
        rbUser.setUserData("ROLE_USER"); // Приховані дані, прив'язані до кнопки
        rbUser.setSelected(true); // Вибрано за замовчуванням

        RadioButton rbAdmin = new RadioButton("Адміністратор");
        rbAdmin.setToggleGroup(roleGroup);
        rbAdmin.setUserData("ROLE_ADMIN");

        roleGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle != null) {
                statusLabel.setText("RadioButton: обрано " + newToggle.getUserData());
            }
        });

        HBox radioBox = new HBox(15, rbUser, rbAdmin);

        // Button (setDefaultButton -> Enter, setCancelButton -> Esc)
        Button submitBtn = new Button("Підтвердити (Enter)");
        submitBtn.setDefaultButton(true); // Спрацьовує при натисканні Enter у вікні

        submitBtn.setOnAction(e -> {
            Toggle selected = roleGroup.getSelectedToggle();
            Object role = (selected != null) ? selected.getUserData() : "не обрано";
            statusLabel.setText("Submit (Enter): Логін=" + loginField.getText() + ", Роль=" + role);
        });

        Button clearBtn = new Button("Очистити (Esc)");
        clearBtn.setCancelButton(true); // Спрацьовує при натисканні Esc у вікні

        clearBtn.setOnAction(e -> {
            loginField.setText("");
            passwordField.setText("");
            checkBox.setSelected(false);
            checkBox.setIndeterminate(false);
            statusLabel.setText("Cancel (Esc): форму очищено!");
        });


        HBox buttonsBox = new HBox(10, submitBtn, clearBtn);

        VBox vBox = new VBox(12);
        vBox.setPadding(new Insets(15));
        vBox.getChildren().addAll(
                titleLabel,
                loginField,
                passwordField,
                checkBox,
                radioBox,
                buttonsBox,
                new Separator(),
                statusLabel
        );

        Scene scene = new Scene(vBox, 420, 360);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
