package org.openjfx.controllers;

import org.openjfx.navigation.NavigationAware;
import org.openjfx.navigation.NavigationManager;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginViewController implements NavigationAware {
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;

    private NavigationManager navigationManager;

    @FXML
    private void login() {
    }

    @Override
    public void setNavigationManager(NavigationManager navigationManager) {
        this.navigationManager = navigationManager;
    }
}
