package org.openjfx.navigation;

import java.io.IOException;
import java.net.URL;

import org.openjfx.Usuario;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

public class NavigationManager {

    private BorderPane rootLayout;
    private Usuario usuario;

    private ReadOnlyObjectWrapper<ViewType> viewType = new ReadOnlyObjectWrapper<>();

    public NavigationManager(BorderPane rootLayout) {
        this.rootLayout = rootLayout;
        this.usuario = new Usuario();
    }

    public void navigateTo(ViewType viewType) {
        this.viewType.set(viewType);
        System.out.println(usuario == null);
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
            if (viewController instanceof UsuarioAware usuario) {
                usuario.setUsuario(this.usuario);
            }

            rootLayout.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ReadOnlyObjectWrapper<ViewType> getViewProperty() {
        return viewType;
    }

    public ViewType getViewType() {
        return viewType.get();
    }

}
