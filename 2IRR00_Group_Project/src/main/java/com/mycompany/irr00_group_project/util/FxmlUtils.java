package com.mycompany.irr00_group_project.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

/**
 * Utility class for injecting FXML layouts into AnchorPanes.
 */
public class FxmlUtils {

    /**
     * Loads an FXML file and injects its content into the specified AnchorPane.
     * Optionally sets a controller for the loaded FXML.
     * @param fxmlPath name of the FXML file (without extension) located in /fxml-files/ directory
     * @param anchorPane the AnchorPane where the loaded content should be injected
     * @param controller the controller to associate with the FXML (can be null)
     */
    public static void injectFXMLIntoAnchorPane(String fxmlPath,
                                                AnchorPane anchorPane, Object controller,
                                                double top, double left) {
        try {
            FXMLLoader loader =
                    new FXMLLoader(FxmlUtils.class
                            .getResource("/fxml-files/" + fxmlPath + ".fxml"));
            if (controller != null) {
                loader.setController(controller);
            }

            Parent content = loader.load();

            anchorPane.getChildren().add(content);

            // Anchor all sides
            AnchorPane.setTopAnchor(content, top);
            AnchorPane.setLeftAnchor(content, left);

        } catch (IOException e) {
            throw new RuntimeException("Failed to inject FXML into AnchorPane: " + fxmlPath, e);
        }
    }
}

