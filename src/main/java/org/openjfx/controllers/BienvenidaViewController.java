package org.openjfx.controllers;

import org.openjfx.navigation.NavigationAware;
import org.openjfx.navigation.NavigationManager;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class BienvenidaViewController implements NavigationAware {

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager navigationManager) {
        // TODO Auto-generated method stub
        this.navigationManager = navigationManager;
    }

}
