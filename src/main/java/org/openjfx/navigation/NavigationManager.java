package org.openjfx.navigation;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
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

        FXMLLoader loader = new FXMLLoader(location);
        try {

            Parent view = loader.load();
            Object viewController = loader.getController();
            if (viewController instanceof NavigationAware navegable) {
                navegable.setNavigationManager(this);
            }

            rootLayout.setCenter(view);
        } catch (IOException e) {
            // TODO: Excepción
        }
    }
}
