package com.bank.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class LoginView {
    private final VBox root;
    private final TextField usernameField;
    private final PasswordField passwordField;
    private final Button loginButton;
    private final Label statusLabel;

    public LoginView() {
        Label titleLabel = new Label("Banking System Login");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(260);

        passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(260);

        loginButton = new Button("Login");
        statusLabel = new Label();

        root = new VBox(12, titleLabel, usernameField, passwordField, loginButton, statusLabel);
        root.setPadding(new Insets(24));
        root.setAlignment(Pos.CENTER);
    }

    public Parent getView() {
        return root;
    }

    public String getUsername() {
        return usernameField.getText().trim();
    }

    public String getPassword() {
        return passwordField.getText();
    }

    public Button getLoginButton() {
        return loginButton;
    }

    public void setStatusMessage(String message) {
        statusLabel.setText(message);
    }

    public void clearInputs() {
        usernameField.clear();
        passwordField.clear();
    }
}