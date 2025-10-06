package com.mycompany.irr00_group_project.new_gui;

import controller.SceneController;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

/**
 * Represents the login screen UI for the Roomies application.
 * Provides a pane with username and password fields, a login button,
 * an error message, and a register option.
 */
public class LogInView {

    /**
     * Creates and returns the login UI pane.
     * @param controller the scene controller used to switch scenes (if needed)
     * @return an AnchorPane containing the login interface
     */
    public AnchorPane createLogInPane(SceneController controller) {
        AnchorPane pane = new AnchorPane();
        pane.setPrefSize(343, 446);
        pane.setStyle("-fx-background-color: linear-gradient(to bottom, #00aaff, #0059b3);");

        Text title = new Text("Welcome to Roomies");
        title.setLayoutX(32);
        title.setLayoutY(67);
        title.setFill(Color.WHITE);
        title.setFont(Font.font("Segoe UI", 28));

        Text subtitle = new Text("Log in to organize your home life with ease");
        subtitle.setLayoutX(32);
        subtitle.setLayoutY(88);
        subtitle.setFill(Color.LIGHTGRAY);
        subtitle.setFont(Font.font("Segoe UI", 16));

        Text usernameLabel = new Text("Username");
        usernameLabel.setLayoutX(84);
        usernameLabel.setLayoutY(178);
        usernameLabel.setFill(Color.LIGHTGRAY);
        usernameLabel.setFont(Font.font("Segoe UI", 12));

        TextField usernameField = new TextField();
        usernameField.setLayoutX(79);
        usernameField.setLayoutY(183);
        usernameField.setPrefSize(188, 32);
        styleTextField(usernameField);

        Text passwordLabel = new Text("Password");
        passwordLabel.setLayoutX(84);
        passwordLabel.setLayoutY(259);
        passwordLabel.setFill(Color.LIGHTGRAY);
        passwordLabel.setFont(Font.font("Segoe UI", 12));

        PasswordField passwordField = new PasswordField();
        passwordField.setLayoutX(79);
        passwordField.setLayoutY(263);
        passwordField.setPrefSize(188, 40);
        styleTextField(passwordField);

        Label errorLabel = new Label("Invalid username or password");
        errorLabel.setLayoutY(310);
        errorLabel.setPrefWidth(343);
        errorLabel.setAlignment(Pos.CENTER);
        errorLabel.setTextFill(Color.RED);
        errorLabel.setFont(Font.font("Segoe UI", 11));
        errorLabel.setVisible(false);

        Button logInButton = new Button("Log in");
        logInButton.setLayoutX(133);
        logInButton.setLayoutY(330);
        logInButton.setPrefSize(80, 39);
        styleButton(logInButton);
        logInButton.setOnAction(e -> {
            String user = usernameField.getText();
            String pass = passwordField.getText();
            if (user.equals("admin") && pass.equals("1234")) {
                errorLabel.setVisible(false);
                System.out.println("Login success");
                // You can replace with scene switch here
            } else {
                errorLabel.setVisible(true);
            }
        });

        Text orText = new Text("or");
        orText.setLayoutY(396);
        orText.setWrappingWidth(343.5);
        orText.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        orText.setFill(Color.LIGHTGRAY);
        orText.setFont(Font.font("Segoe UI", 11));

        Button registerButton = new Button("Register");
        registerButton.setLayoutX(143);
        registerButton.setLayoutY(406);
        registerButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #eeeeee;");
        registerButton.setFont(Font.font("Segoe UI", 12));

        pane.getChildren().addAll(
                title, subtitle,
                usernameLabel, usernameField,
                passwordLabel, passwordField,
                errorLabel,
                logInButton, orText, registerButton
        );

        return pane;
    }

    /**
     * Applies consistent styling to a text field.
     * @param tf the TextField to style
     */
    private void styleTextField(TextField tf) {
        tf.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #333333; -fx-font-size: 14px;" +
                "-fx-background-radius: 10; -fx-border-radius: 10; -fx-padding: 10;" +
                "-fx-border-color: transparent;");
        tf.setEffect(new DropShadow(5, Color.rgb(0, 0, 0, 0.1)));
    }

    /**
     * Applies consistent styling to a button.
     * @param btn the Button to style
     */
    private void styleButton(Button btn) {
        btn.setStyle("-fx-background-color: linear-gradient(to right, #00c6ff, #0072ff);" +
                "-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 12px;" +
                "-fx-background-radius: 30; -fx-border-radius: 30;");
        btn.setEffect(new DropShadow(5, Color.rgb(0, 0, 0, 0.3)));
    }
}

/*
package com.mycompany.irr00_group_project;

import com.mycompany.irr00_group_project.new_gui.LogInView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Place where the app is launched.
public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        SceneController controller = new SceneController(); // Assuming constructor needs no args

        LogInView loginView = new LogInView();
        Scene scene = new Scene(loginView.createLogInPane(controller));

        primaryStage.setTitle("Roomies Login");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
 */
