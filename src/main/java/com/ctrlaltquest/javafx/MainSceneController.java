package com.ctrlaltquest.javafx;

import com.ctrlaltquest.service.MonitoringService;
import com.ctrlaltquest.service.UserService;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MainSceneController {
    @FXML private ImageView avatarImage;
    @FXML private Label usernameLabel;
    @FXML private ProgressBar xpBar;
    @FXML private Label levelLabel;
    @FXML private ListView<String> missionsList;

    @Autowired private UserService userService;
    @Autowired private MonitoringService monitoringService;

    public void initialize() {
        // Cargar datos iniciales
        // Ej: usernameLabel.setText(userService.getUserProfile(1L).getUsername());

        // Timeline para updates dinámicos cada 10s
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(10), event -> updateUI()));
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
    }

    private void updateUI() {
        // Actualizar xpBar con animación
        xpBar.setProgress(0.5);  // Placeholder, anima de 0 a valor
        // missionsList.getItems().add(monitoringService.getActiveApp());
    }

    @FXML
    private void startMonitoring() {
        // Iniciar thread de monitoreo interactivo
    }
}