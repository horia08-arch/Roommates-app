
package com.mycompany.irr00_group_project;

import controller.SceneController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.util.Objects;

/**
 * Main application class that serves as the entry point for the JavaFX Roomies app.
 * Initializes the primary stage with the login scene and sets up the scene controller.
 */
public class App extends Application {

    /**
     * The main method that launches the JavaFX application.
     * @param args the command-line arguments passed to the application
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Initializes and displays the login stage of the application.
     * Loads the EntryPoint FXML layout, applies the login stylesheet,
     * configures the stage, and connects it with the SceneController.
     * @param logInStage the primary stage provided by the JavaFX runtime
     * @throws Exception if the FXML or resources cannot be loaded
     */
    @Override
    public void start(Stage logInStage) throws Exception {

        FXMLLoader loader =
                new FXMLLoader(Objects.requireNonNull(getClass()
                        .getResource("/fxml-files/EntryPoint.fxml")));
        SceneController controller = new SceneController();
        loader.setController(controller);
        Parent root = loader.load();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(Objects.requireNonNull(getClass()
                .getResource("/css-files/LogInStyles.css"))
                .toExternalForm()
        );
        logInStage.setScene(scene);
        logInStage.setTitle("Roomies");
        logInStage.setResizable(false);

        logInStage.getIcons().add(new Image("/Images/roomies-logo.png"));

        controller.setStage(logInStage);
        controller.setScene(scene);
        controller.setRoot(root);
        logInStage.show();

    }
}
