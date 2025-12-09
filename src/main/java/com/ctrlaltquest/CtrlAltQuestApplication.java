package com.ctrlaltquest;

import javafx.application.Application;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class CtrlAltQuestApplication extends Application {

    private static ConfigurableApplicationContext context;

    public static void main(String[] args) {
        launch(args);  // Lanza JavaFX, que inicializa Spring dentro
    }

    @Override
    public void start(Stage primaryStage) {
        // Inicializa Spring Boot context
        context = SpringApplication.run(CtrlAltQuestApplication.class);

        // Carga la escena principal de JavaFX (dashboard interactivo)
        // Por ahora, placeholder; complementaremos con FXML
        primaryStage.setTitle("Ctrl+Alt+Quest - Tu PC como Aventura");
        primaryStage.show();
    }

    @Override
    public void stop() {
        // Cierra Spring context al cerrar la app
        context.close();
    }
}