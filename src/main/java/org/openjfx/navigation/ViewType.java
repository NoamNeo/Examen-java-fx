package org.openjfx.navigation;

import org.openjfx.App;

public enum ViewType {
    LOGIN(App.VIEWS_DIR + "login-view.fxml", "Vista de login"),
    BIENVENIDA(App.VIEWS_DIR + "bienvenida-view.fxml", "Vista de vienvenida");

    private final String fxmlPath;
    private final String title;

    ViewType(String fxmlPath, String title) {
        this.fxmlPath = fxmlPath;
        this.title = title;
    }

    public String getFxmlPath() {
        return fxmlPath;
    }

    public String getTitle() {
        return title;
    }

}
