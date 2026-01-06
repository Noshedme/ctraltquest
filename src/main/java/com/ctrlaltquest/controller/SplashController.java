package com.ctrlaltquest.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

public class SplashController {

    @FXML
    private ProgressBar progressBar;

    @FXML
    private MediaView mediaView;

    @FXML
    private Label loadingLabel;

    private MediaPlayer mediaPlayer;
    private AudioClip loadingSound;

    @FXML
    public void initialize() {

        // 🎬 VIDEO
        Media media = new Media(
                getClass().getResource("/media/splash.mp4").toExternalForm()
        );

        mediaPlayer = new MediaPlayer(media);
        mediaView.setMediaPlayer(mediaPlayer);
        mediaPlayer.play();

        // 🔊 SONIDO
        loadingSound = new AudioClip(
                getClass().getResource("/sounds/loading.wav").toExternalForm()
        );
        loadingSound.setCycleCount(AudioClip.INDEFINITE);
        loadingSound.setVolume(0.6);
        loadingSound.play();

        // 🔹 estado inicial visible
        progressBar.setProgress(0);
        setLoadingLabel(0);
    }

    // 🔥 ESTE MÉTODO ES LA CLAVE
    public void setProgress(double value) {
        progressBar.setProgress(value);
        setLoadingLabel((int) Math.round(value * 100));
    }

    public void stopEffects() {
        if (mediaPlayer != null) mediaPlayer.stop();
        if (loadingSound != null) loadingSound.stop();
    }

    private void setLoadingLabel(int percent) {
        if (loadingLabel != null) {
            loadingLabel.setText("Invocando aventura... " + percent + "%");
        }
    }
}
