package com.ctrlaltquest.javafx;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class MainSceneController {

    @FXML private ImageView avatarImage;
    @FXML private Label usernameLabel;
    @FXML private ProgressBar xpBar;
    @FXML private Label levelLabel;
    @FXML private ListView<String> missionsList;

    public void initialize() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(10), e -> updateUI()));
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
    }

    private void updateUI() {
        xpBar.setProgress(0.5);
    }

    @FXML
    private void startMonitoring() {
        // lógica luego
    }
}
