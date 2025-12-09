package com.ctrlaltquest.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SplashController {

    @FXML
    private ProgressBar progressBar;

    @FXML
    private ImageView logoView;

    @FXML
    public void initialize() {
        // Cargar logo desde resources/images/logo.png
        logoView.setImage(new Image("/images/logo.png"));
    }

    public ProgressBar getProgressBar() {
        return progressBar;
    }
}
