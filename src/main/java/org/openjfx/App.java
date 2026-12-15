package org.openjfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

import org.openjfx.controllers.MainLayoutController;
import org.openjfx.navigation.NavigationManager;
import org.openjfx.navigation.ViewType;

/**
 * JavaFX App
 */
public class App extends Application {

    public static final String VIEWS_DIR = "/org/openjfx/views/";
    private static final String MAIN_LAYOUT_FILE = VIEWS_DIR + "main-layout.fxml";

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        URL location = getClass().getResource(MAIN_LAYOUT_FILE);
        if (location == null) {
            throw new IllegalArgumentException("Recurso no econtrado: " + MAIN_LAYOUT_FILE);
        }

        FXMLLoader loader = new FXMLLoader(location);
        BorderPane layout = loader.load();
        MainLayoutController mainLayoutController = loader.getController();
        NavigationManager navigationManager = new NavigationManager(layout);

        mainLayoutController.setNavigationManager(navigationManager);

        navigationManager.navigateTo(ViewType.LOGIN);
        scene = new Scene(layout, 640, 480);
        stage.setTitle("Examen javafx");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}
