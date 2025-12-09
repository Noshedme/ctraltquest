// src/main/java/com/ctrlaltquest/CtrlAltQuestApplication.java
package com.ctrlaltquest;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.IOException;

@SpringBootApplication
public class CtrlAltQuestApplication extends Application {

    private static ConfigurableApplicationContext context;

    public static void main(String[] args) {
        Application.launch(CtrlAltQuestApplication.class, args);
    }

    @Override
    public void start(Stage primaryStage) {

        // Ocultar la ventana vacía inicial
        primaryStage.hide();

        // ===== 1. Iniciar Spring Boot =====
        context = SpringApplication.run(CtrlAltQuestApplication.class);

        try {
            // ===== 2. Cargar SPLASH =====
            FXMLLoader splashLoader = new FXMLLoader(getClass().getResource("/fxml/splash.fxml"));
            Parent splashRoot = splashLoader.load();

            var splashController = splashLoader.getController();

            Stage splashStage = new Stage();
            splashStage.setScene(new Scene(splashRoot));
            splashStage.setTitle("Cargando Ctrl+Alt+Quest...");
            splashStage.setResizable(false);
            splashStage.show();

            // ===== 3. Animación de carga =====
            new Thread(() -> {
                for (int i = 0; i <= 100; i++) {
                    int progress = i;
                    try { Thread.sleep(60); } catch (InterruptedException ignored) {}

                    Platform.runLater(() ->
                        splashController.getProgressBar().setProgress(progress / 100.0)
                    );
                }

                Platform.runLater(() -> {
                    splashStage.close();
                    showMainLogin();
                });

            }).start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showMainLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            loader.setControllerFactory(context::getBean);

            Scene scene = new Scene(loader.load(), 800, 600);

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Ctrl+Alt+Quest - Iniciar Sesión");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        context.close();
        Platform.exit();
    }
}
