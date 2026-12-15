package org.openjfx.controllers;

import org.openjfx.navigation.NavigationAware;
import org.openjfx.navigation.NavigationManager;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class BienvenidaViewContoller implements NavigationAware {

    @FXML
    private Label mensajeBienvenida;

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager navigationManager) {
        // TODO Auto-generated method stub
        this.navigationManager = navigationManager;
    }

}
