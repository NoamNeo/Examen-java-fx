package org.openjfx.navigation;

import java.net.URL;

import javafx.scene.layout.BorderPane;

public class NavigationManager {

    private BorderPane rootLayout;

    public NavigationManager(BorderPane rootLayout) {
        this.rootLayout = rootLayout;
    }

    public void navigateTo(ViewType viewType) {
        URL location = getClass().getResource(viewType.getFxmlPath());
        if (location == null) {
            throw new IllegalArgumentException("No se pudo encontrar el recurso: " + viewType.getFxmlPath());
        }

    }
}
