// src/main/java/com/ctrlaltquest/CtrlAltQuestApplication.java
package com.ctrlaltquest;

import com.ctrlaltquest.controller.SplashController;
import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Duration;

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

        // Ocultar ventana inicial vacía
        primaryStage.hide();

        // 1. Iniciar Spring Boot
        context = SpringApplication.run(CtrlAltQuestApplication.class);

        try {
            // 2. Cargar SPLASH
            FXMLLoader splashLoader =
                    new FXMLLoader(getClass().getResource("/fxml/splash.fxml"));
            Parent splashRoot = splashLoader.load();

            SplashController splashController = splashLoader.getController();

            Scene splashScene = new Scene(splashRoot);

            Stage splashStage = new Stage();
            splashStage.setScene(splashScene);
            splashStage.setTitle("Cargando Ctrl+Alt+Quest...");
            splashStage.setResizable(false);
            splashStage.centerOnScreen();
            splashStage.show();

            // 3. PROGRESO CONTROLADO DESDE AQUÍ
            new Thread(() -> {
                for (int i = 0; i <= 100; i++) {
                    final double value = i / 100.0;

                    try {
                        Thread.sleep(45);
                    } catch (InterruptedException ignored) {}

                    Platform.runLater(() ->
                            splashController.setProgress(value)
                    );
                }

                Platform.runLater(() -> {
                    // ✨ Fade elegante antes de pasar al login
                    FadeTransition fade = new FadeTransition(
                            Duration.millis(600),
                            splashRoot
                    );
                    fade.setFromValue(1);
                    fade.setToValue(0);

                    fade.setOnFinished(e -> {
                        splashController.stopEffects();
                        splashStage.close();
                        showMainLogin();
                    });

                    fade.play();
                });

            }).start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showMainLogin() {
        try {
            FXMLLoader loader =
                    new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            loader.setControllerFactory(context::getBean);

            Scene scene = new Scene(loader.load(), 800, 600);

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Ctrl+Alt+Quest - Iniciar Sesión");
            stage.centerOnScreen();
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
