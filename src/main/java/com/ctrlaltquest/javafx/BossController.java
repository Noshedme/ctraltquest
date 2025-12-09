package com.ctrlaltquest.javafx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;

public class BossController {

    @FXML private ProgressBar bossHpBar;

    public void initialize() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> updateHp()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void updateHp() {
        bossHpBar.setProgress(0.8);
    }

    @FXML
    private void attackBoss() {
        // lógica futura
    }
}
