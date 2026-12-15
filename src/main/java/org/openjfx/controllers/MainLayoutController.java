package org.openjfx.controllers;

import org.openjfx.navigation.NavigationManager;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainLayoutController {

    @FXML
    private Button cerrarSession;

    private NavigationManager navigationManager;

    public void setNavigationManager(NavigationManager navigationManager) {
        this.navigationManager = navigationManager;
    }
}
