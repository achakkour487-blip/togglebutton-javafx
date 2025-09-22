package com.example.togglebutoonejemplo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        // Crear un ToggleButton
        ToggleButton toggleButton = new ToggleButton("Apagar");

        // Crear una etiqueta para mostrar el estado
        Label statusLabel = new Label("Estado: Apagado");

        // Manejar el evento del ToggleButton
        toggleButton.setOnAction(event -> {
            if (toggleButton.isSelected()) {
                toggleButton.setText("Encender");
                statusLabel.setText("Estado: Encendido");
            } else {
                toggleButton.setText("Apagar");
                statusLabel.setText("Estado: Apagado");
            }
        });

        // Crear el layout
        VBox root = new VBox(10, toggleButton, statusLabel);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // Configurar la escena
        Scene scene = new Scene(root, 300, 150);
        stage.setTitle("Ejemplo ToggleButton JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

