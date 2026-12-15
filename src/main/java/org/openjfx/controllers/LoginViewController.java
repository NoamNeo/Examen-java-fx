package org.openjfx.controllers;

import org.openjfx.navigation.NavigationAware;
import org.openjfx.navigation.NavigationManager;
import org.openjfx.navigation.ViewType;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class LoginViewController implements NavigationAware {
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;
    @FXML
    private Button entrar;
    @FXML
    private Label mensajeError;

    private NavigationManager navigationManager;

    @FXML
    private void initialize() {
        entrar.disableProperty()
                .bind(username.textProperty().isNotEmpty().and(password.textProperty().isNotEmpty()).not());
        mensajeError.setText("");
    }

    @FXML
    private void login() {
        if (username.getText().equals("alumno") && password.getText().equals("javafx")) {
            navigationManager.navigateTo(ViewType.BIENVENIDA);
        } else {
            mensajeError.setText("Contraseña o usuario incorrecto, prueba de nuevo");
            username.setText("");
            password.setText("");
        }
    }

    @Override
    public void setNavigationManager(NavigationManager navigationManager) {
        this.navigationManager = navigationManager;
    }
}
