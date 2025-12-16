package com.ctrlaltquest.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import com.ctrlaltquest.util.SoundFX;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Hyperlink registerLink;

    @FXML
    private Hyperlink recoverLink;

    // 🔊 sonido al pasar el mouse (hover)
    @FXML
    public void initialize() {
        usernameField.setOnMouseEntered(e -> SoundFX.playHover());
        passwordField.setOnMouseEntered(e -> SoundFX.playHover());

        loginButton.setOnMouseEntered(e -> SoundFX.playHover());
        registerLink.setOnMouseEntered(e -> SoundFX.playHover());
        recoverLink.setOnMouseEntered(e -> SoundFX.playHover());
    }

    public void onLogin() {
        SoundFX.playHover(); // sonido click
        System.out.println("Intentando login: " + usernameField.getText());
    }

    public void onRegister() {
        SoundFX.playHover();
        System.out.println("Ir a registro...");
    }

    public void onRecover() {
        SoundFX.playHover();
        System.out.println("Ir a recuperación...");
    }
}
