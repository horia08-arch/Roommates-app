package com.mycompany.irr00_group_project;

import controller.SceneController;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import javafx.scene.control.Label;

/**
 * Test Class for SceneController.
 */
public class SceneControllerTest {

    @Test
    void testContainsRequiredCharacters() {
        SceneController controller = new SceneController();
        assertTrue(controller.checkPassword("Password1!", "Password1!"));
    }

    @Test
    void testPasswordsNotMatchLabel() {
        SceneController controller = new SceneController();
        controller.passwordsNotMatchLabel = new Label();
        assertFalse(controller.checkPassword("password1!", "password1!"));
    }

}
