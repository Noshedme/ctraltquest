package com.ctrlaltquest.controller;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    public void onLogin() {
        System.out.println("Intentando login: " + usernameField.getText());
    }

    public void onRegister() {
        System.out.println("Ir a registro...");
    }

    public void onRecover() {
        System.out.println("Ir a recuperación...");
    }
}
