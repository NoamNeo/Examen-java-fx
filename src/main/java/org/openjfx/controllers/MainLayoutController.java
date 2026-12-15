package org.openjfx.controllers;

import org.openjfx.navigation.NavigationManager;
import org.openjfx.navigation.ViewType;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainLayoutController {

    @FXML
    private Button cerrarSession;

    private NavigationManager navigationManager;

    @FXML
    public void setNavigationManager(NavigationManager navigationManager) {
        this.navigationManager = navigationManager;
        setBindings();
    }

    @FXML
    private void setBindings() {
        cerrarSession.disableProperty()
                .bind(Bindings.createBooleanBinding(
                        () -> navigationManager.getViewType().equals(ViewType.LOGIN),
                        navigationManager.getViewProperty()));
    }

    @FXML
    private void cerrarSesion() {
        navigationManager.navigateTo(ViewType.LOGIN);
    }
}
