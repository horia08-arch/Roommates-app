package controller;

import com.mycompany.irr00_group_project.CashCalculator;
import com.mycompany.irr00_group_project.mapper.AccountMapper;
import com.mycompany.irr00_group_project.mapper.ApartmentMapper;
import com.mycompany.irr00_group_project.model.Account;
import com.mycompany.irr00_group_project.model.Apartment;
import com.mycompany.irr00_group_project.model.Chore;
import com.mycompany.irr00_group_project.util.CSVUtils;
import com.mycompany.irr00_group_project.util.ColorGenerator;
import com.mycompany.irr00_group_project.util.FxmlUtils;
import com.mycompany.irr00_group_project.util.SlideFX;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Class for controlling the scenes of the app.
 */
public class SceneController implements Initializable {

    // Log In Variables
    private final AccountMapper accountMapper = new AccountMapper();
    private final ApartmentMapper apartmentMapper = new ApartmentMapper();
    private Apartment apartment;
    private Account account = new Account();

    @FXML
    public PasswordField confirmPasswordField;
    @FXML
    public Label passwordsNotMatchLabel;
    @FXML
    public TextField apartmentField;
    @FXML
    public TextField registerUsernameField;
    @FXML
    public PasswordField registerPasswordField;
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label logInErrorLabel;
    @FXML
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private ComboBox<String> apartmentComboBox = new ComboBox<>();
    @FXML
    private Label emailNotValidLabel;

    // Main Lobby Variables
    private boolean isMenuRevealed = true;

    @FXML
    private Label addressID;
    @FXML
    private Circle avatarCircle;
    @FXML
    private Label avatar;
    @FXML
    private Pane sideMenu;
    @FXML
    private AnchorPane workspace;

    // Variables for Chore Workspace
    List<BorderPane> chores = new ArrayList<>();

    // Variables for Grocery List
    @FXML
    private VBox grocerySpace;

    @FXML
    private Label choreLabel;
    @FXML
    private ImageView choreDifficulty;
    @FXML
    private Label choreDescription;
    @FXML
    private Label choreRemainingDays;
    @FXML
    private Label choreAssigned;
    @FXML
    private Circle choreStatus;
    @FXML
    private VBox choreSpace;
    @FXML
    private Accordion choreDropdown;

    // variables for ChoreManager class
    @FXML
    private ChoiceBox<Integer> difficultyBox;
    @FXML
    private TextField choreNameField;
    @FXML
    private TextField descriptionField;
    @FXML
    private ChoiceBox<Account> assignedTenantField;
    @FXML
    private DatePicker deadlineField;
    @FXML
    private TextField daysToResetField;
    @FXML
    private CheckBox recurrentField;

    // Apartment List Variables
    @FXML
    private VBox apartmentSpace;

    // Stage Variables
    private Stage stage;
    private Scene scene;
    private Parent root;
    private final Image logo = new Image("/Images/roomies-logo.png");

    private Apartment currentApartment;

    // Utility Functions for Controller Persist
    /**
     * Sets the primary stage for the controller.
     * @param stage the JavaFX stage to set
     */
    public void setStage(Stage stage) {
        this.stage = stage;
    }

    /**
     * Sets the current scene for the controller.
     * @param scene the JavaFX scene to set
     */
    public void setScene(Scene scene) {
        this.scene = scene;
    }

    /**
     * Sets the root node for the controller.
     * @param root the root node to set
     */
    public void setRoot(Parent root) {
        this.root = root;
    }

    /**
     * Initializes the scene controller after the FXML is loaded.
     * Sets the apartment list in the UI and initializes the difficulty box with values 1–5.
     * @param url the location used to resolve relative paths for the root object, or null
     * @param resourceBundle the resources used to localize the root object, or null
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setApartmentList(apartmentMapper.extractAvailableApartments());
        if (difficultyBox != null) {
            difficultyBox.setItems(FXCollections.observableArrayList(1, 2, 3, 4, 5));
            difficultyBox.setValue(1);
            System.out.println("AddChoreController initialized");
        }
    }

    /**
     * Changes the current scene by loading a new FXML layout and applying a CSS stylesheet.
     * @param rootAddress the name of the FXML file (without extension)
     * @param stylingAddress the name of the CSS file (without extension)
     * @throws IOException if loading the FXML or CSS fails
     */
    private void changeScene(String rootAddress, String stylingAddress) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass()
                .getResource("/fxml-files/" + rootAddress + ".fxml"));
        loader.setController(this);
        this.root = loader.load();
        this.scene.setRoot(this.root);
        scene.getStylesheets().add(Objects.requireNonNull(getClass()
                .getResource("/css-files/" + stylingAddress + ".css")).toExternalForm());
        this.stage.setTitle("Roomies");
        this.stage.setResizable(false);
        this.stage.getIcons().add(logo);
    }

    /**
     * Loads an FXML and injects it into a target layout component,
     * using a shared controller instance (no fx:controller declarations in FXMLs).
     *
     * @param fxmlPath   The FXML file path to load (e.g. "/fxml-files/ChoreWorkspace.fxml").
     * @param target     The Parent container to inject into (e.g. VBox, StackPane).
     */
    public void injectInto(String fxmlPath, Accordion target) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass()
                    .getResource("/fxml-files/" + fxmlPath + ".fxml"));
            loader.setController(this);  // shared controller
            Parent loadedContent = loader.load();
            if (loadedContent instanceof TitledPane card) {
                target.getPanes().setAll(card);
            }  // inject into target container
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load: " + fxmlPath, e);
        }
    }

    // Chore Workspace Functions

    /**
     * Sets the visual style of a chore status indicator circle based on its status.
     * Applies a green fill for "finished", red for "overdue", and transparent for "inProgress".
     * @param status the chore status string ("finished", "inProgress", "overdue")
     * @param indicator the circle to be styled accordingly
     */
    private void setCompleted(String status, Circle indicator) {
        switch (status) {
            case "finished":
                indicator.setStyle(
                        "-fx-stroke: #72ff4b;"
                        + "-fx-fill: #72ff4b;"
                );
                break;
            case "inProgress":
                indicator.setStyle(
                    "-fx-stroke: transparent;"
                    + "-fx-fill: transparent;"
                );
                break;
            case "overdue":
                indicator.setStyle(
                        "-fx-stroke: #ff4b4b;"
                        + "-fx-fill: #ff4b4b;"
                );
                break;
            default:
                break;
        }
    }

    /**
     * Creates a UI card for a given chore using the Chore.fxml layout.
     * Populates the card with chore details such as name, description, difficulty, status, etc.,
     * and sets up the delete button functionality.
     * @param chore the chore to be represented in the UI
     * @return the created BorderPane representing the chore card
     */
    private BorderPane createChoreCard(Chore chore) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml-files/Chore.fxml"));
            loader.setController(this); // Shared controller
            BorderPane card = loader.load();

            Label label = (Label) card.lookup("#choreLabel");
            if (label != null) {
                label.setText(chore.getName());
            }

            Label desc = (Label) card.lookup("#choreDescription");
            if (desc != null) {
                desc.setText(chore.getDescription());
            }

            Label remaining = (Label) card.lookup("#choreRemainingDays");
            if (remaining != null) {
                long daysLeft = chore.getRemainingDaysToReset();
                remaining.setText(daysLeft + " days left");
            }

            Label assigned = (Label) card.lookup("#choreAssigned");
            if (assigned != null && chore.getAssignedTenant() != null) {
                Account aux = chore.getAssignedTenant();
                assigned.setText(aux.getFirstName() + " " + aux.getLastName());
            }

            ImageView difficulty = (ImageView) card.lookup("#choreDifficulty");
            if (difficulty != null) {
                String imagePath = switch (chore.getDifficulty()) {
                    case 1 -> "/Images/quick.png";
                    case 2 -> "/Images/leisurely.png";
                    case 3 -> "/Images/average.png";
                    case 4 -> "/Images/difficult.png";
                    case 5 -> "/Images/very hard.png";
                    default -> null;
                };
                if (imagePath != null) {
                    difficulty.setImage(new Image(imagePath));
                }
            }

            Circle complete = (Circle) card.lookup("#choreStatus");
            if (complete != null) {
                if (chore.isFinished()) {
                    setCompleted("finished", complete);
                } else if (chore.getRemainingDaysToReset() < 0) {
                    setCompleted("overdue", complete);
                } else {
                    setCompleted("inProgress", complete);
                }
            }

            // Set up delete button action
            Button deleteButton = (Button) card.lookup("#deleteChoreButton");
            if (deleteButton != null) {
                deleteButton.setOnAction(e -> deleteChore(chore));
            }

            card.setId("chore-" + chores.size());
            return card;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load Chore.fxml", e);
        }
    }

    /**
     * Creates a UI card for a grocery item using the Grocery.fxml layout.
     *
     * @param itemName the name of the grocery item; used to set the ID of the card
     * @param taken true if the item has been taken, false otherwise
     * @return the fully constructed BorderPane representing the item card
     */
    private BorderPane createItemCard(String itemName, boolean taken) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml-files/Grocery.fxml"));
            loader.setController(this); // Shared controller
            BorderPane card = loader.load();

            Label groceryName = (Label) card.lookup("#groceryNameLabel");
            Label takenOrNot = (Label) card.lookup("#takenOrNotLabel");
            card.setId(itemName);

            return card;
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Chore.fxml", e);
        }
    }

    /**
     * Attaches toggle logic for expanding and collapsing the chore card.
     * @param choreCard the chore card to attach logic to
     */
    private void attachToggleLogic(BorderPane choreCard) {
        Node header = choreCard.lookup("#choreHeader");

        if (header != null) {
            header.setOnMouseClicked(event -> SlideFX.toggleCollapse(choreCard));
        } else {
            System.err.println("Header node not found in choreCard with ID: " + choreCard.getId());
        }

        Node center = choreCard.lookup("#choreContent");
        Node footer = choreCard.lookup("#choreFooter");
        if (center instanceof Pane pane && footer instanceof Pane pane1) {
            pane.setVisible(false);
            pane1.setVisible(false);
            pane.setManaged(false);
            pane1.setManaged(false);
            center.setUserData(true); // true means collapsed
            choreCard.setPrefHeight(Region.USE_COMPUTED_SIZE);
        }
    }

    /**
     * Populates the chore list UI with chore cards.
     * @param container the VBox container where the chore cards will be added
     * @param chores the list of chores to display
     */
    public void populateChoreList(VBox container, List<Chore> chores) {
        container.getChildren().clear();
        this.chores.clear();

        for (Chore chore : chores) {
            BorderPane card = createChoreCard(chore);
            attachToggleLogic(card);
            this.chores.add(card);
            container.getChildren().add(card);
        }
    }

    /**
     * Deletes a chore from the apartment's chore list and removes its card from the UI.
     * @param chore The chore to delete
     */
    private void deleteChore(Chore chore) {
        // Remove the chore from the apartment's chore list using ChoreManager
        apartment.getChoreManager().deleteChore(chore);

        // Refresh the UI to reflect the changes
        if (choreSpace != null) {
            loadChoreWorkspace();
        }
    }

    /**
     * Loads the chore workspace and sets up the add chore button.
     */
    public void loadChoreWorkspace() {
        // 1. Inject the FXML VBox layout into the target anchor pane
        workspace.getChildren().clear();
        FxmlUtils.injectFXMLIntoAnchorPane("ChoreListStage", workspace, this, 50, 100);

        // 3. Wire logic
        if (choreSpace != null) {
            populateChoreList(choreSpace, apartment.getChores());

            // Find the add chore button and set its action
            Button addChoreButton = (Button) choreSpace.lookup("#addChoreButton");
            if (addChoreButton != null) {
                addChoreButton.setOnAction(e -> {
                    try {
                        addChoreButtonPressed(e);
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                });
            }
        } else {
            throw new RuntimeException("ChoreSpace is null");
        }
    }

    ///**
    // * Loads the grocery list view into the workspace and sets up UI interactions.
    //* Injects the FXML layout for the grocery list, finds the "Add Item" button,
    // * and assigns it an event handler that triggers when the button is clicked.
    // * If the `grocerySpace` is not null, this method prepares the UI for user interaction
    // * by setting up logic to respond to button clicks.
    // */
    //public void loadGroceryList() {
    //    // 1. Inject the FXML VBox layout into the target anchor pane
    //    FXMLUtils.injectFXMLIntoAnchorPane("GroceryList", workspace, this);

    //    // 3. Wire logic
    //    if (grocerySpace != null) {
    //        // populate grocery list

    //        // Find the add item button and set its action
    //        Button addItemButton = (Button) grocerySpace.lookup("#addItemButton");
    //        if (addItemButton != null) {
    //            addItemButton.setOnAction(e -> {
    //                try {
    //                    addChoreButtonPressed(e);
    //                } catch (IOException ex) {
    //                    ex.printStackTrace();
    //                }
    //            });
    //        }
    //    }
    //}

    // Log In Scene Functions
    /**
     * Method for opening the main window after pressing the login button in the login stage
     * if you type "admin" for username and password.
     * @param event for the button press event
     * @throws IOException for any exceptions
     */
    @FXML
    public void logInButtonPressed(ActionEvent event) throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (accountMapper.verifyLogin(username, password)
                || (username.equals("admin") && password.equals("admin"))) {
            this.account = accountMapper.findById(username);
            this.apartment = apartmentMapper.findById(account.getApartmentId());
            goToMainScene();
        } else {
            logInErrorLabel.setVisible(true);
            usernameField.clear();
            passwordField.clear();
        }
    }

    /**
     * Method for going back to the log in window after pressing the log-out button
     * in the main window.
     * @param event         for the button press event
     * @throws IOException  for any exceptions
     */
    public void logOutButtonPressed(ActionEvent event) throws IOException {
        changeScene("EntryPoint", "LogInStyles");
        this.stage.show();
    }

    /**
     * Method for going to the register stage when pressing the register button on the log-in page.
     * @param actionEvent   for the button press event
     * @throws IOException  for any exceptions
     */
    @FXML
    public void registerButtonPressed(ActionEvent actionEvent) throws IOException {
        changeScene("RegisterStage", "RegisterStyles");
        this.stage.show();
    }

    /**
     * Method for registering user to a new account.
     * @param event         for the register button pressed event
     * @throws IOException  for any exceptions
     */
    @FXML
    public void registerUserPressed(ActionEvent event) throws Exception {
        String username = registerUsernameField.getText();
        String password = registerPasswordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (checkPassword(password, confirmPassword) && checkEmail(username)
                && !accountMapper.doesEmailExist(username)
                && !firstNameField.getText().isEmpty()
                && !lastNameField.getText().isEmpty()
                && apartmentComboBox.getSelectionModel().getSelectedItem() != null) {
            account.setEmail(username);
            account.setPassword(accountMapper.createHash(password));
            account.setFirstName(firstNameField.getText());
            account.setLastName(lastNameField.getText());
            account.setJoinDate(LocalDate.now());
            account.setApartmentId(apartmentComboBox.getSelectionModel().getSelectedItem());
            account.setID(accountMapper.getLastId());
            accountMapper.registerAccount(account);
            this.apartment = apartmentMapper.findById(account.getApartmentId());
            goToMainScene();
        } else {
            if (accountMapper.doesEmailExist(username)) {

                passwordsNotMatchLabel.setVisible(false);
                emailNotValidLabel.setText("Email already registered");
                emailNotValidLabel.setVisible(true);

            } else if (!checkEmail(username)) {
                registerUsernameField.clear();

                passwordsNotMatchLabel.setVisible(false);
                emailNotValidLabel.setText("Email does not exist / is invalid");
                emailNotValidLabel.setVisible(true);
            } else {
                registerUsernameField.clear();
                passwordsNotMatchLabel.setVisible(true);
                emailNotValidLabel.setVisible(false);
            }
            registerPasswordField.clear();
            confirmPasswordField.clear();
        }
    }

    /**
     * Method for opening apartment stage when 'Add Apartment' button is pressed.
     * @param event         for the add apartment button pressed event.
     * @throws IOException  for any exceptions
     */
    @FXML
    public void onAddApartmentPressed(ActionEvent event) throws Exception {
        Stage addApartmentStage = new Stage();
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass()
                .getResource("/fxml-files/AddApartment.fxml")));
        Scene scene = new Scene(root);
        scene.getStylesheets().add(Objects.requireNonNull(getClass()
                .getResource("/css-files/AddApartmentStyle.css")).toExternalForm());
        addApartmentStage.setScene(scene);
        addApartmentStage.setTitle("Add Grocery");
        addApartmentStage.setResizable(false);
        addApartmentStage.getIcons().add(new Image("/Images/roomies-logo.png"));

        addApartmentStage.setOnHidden(e -> setApartmentList(
                apartmentMapper.extractAvailableApartments()));

        addApartmentStage.show();
    }

    /**
     * Method for adding a new apartment to the database.
     * @param event for the add apartment pressed event.
     * @throws IOException  for any exceptions
     */
    @FXML
    public void addApartment(ActionEvent event) throws Exception {
        String apartmentName = apartmentField.getText();

        if (apartmentName != null && !apartmentName.isEmpty()) {
            Apartment apartment = new Apartment(apartmentName, new ArrayList<>(),
                    new ArrayList<>(), new CashCalculator(new ArrayList<>()));
            apartmentMapper.addApartment(apartment);
            Stage currentStage = (Stage) apartmentField.getScene().getWindow();
            currentStage.close();
        }
    }

    /**
     * Method to populate the ComboBox with available apartments from the database.
     * @param apartmentList the list of available apartments.
     */
    private void setApartmentList(List<String> apartmentList) {
        apartmentComboBox.setItems(FXCollections.observableArrayList(apartmentList));
    }

    /**
     * Method for checking if the entered password contains the required characters.
     * The password should include:
     *  - at least an uppercase letter
     *  - at least a lowercase letter
     *  - at least a digit
     *  - at least a special character
     * @param password the password entered by the user
     * @return true, if the password contains the required characters, and false otherwise.
     */
    private boolean containsRequiredCharacters(String password) {
        String regex = "^(?=.*[a-z])(?=."
                + "*[A-Z])(?=.*\\d)"
                + "(?=.*[-+_!@#$%^&*., ?]).+$";
        Pattern p = Pattern.compile(regex);
        Matcher m = p.matcher(password);
        return m.matches();
    }

    /**
     * Checks if the entered passwords are valid. They should be at least 8 characters long,
     * be strong enough (contain uppercase and lowercase letters,
     * as well as digits and special characters),
     * and be identical.
     * @param password the password entered inside the 'password' field by the user.
     * @param confirmPassword the password entered inside the 'confirm password' field by the user.
     * @return true, if the two passwords are valid, and false otherwise.
     */
    public boolean checkPassword(String password, String confirmPassword) {
        if (password.length() < 8) {
            passwordsNotMatchLabel.setText("Password should be at least 8 characters long");
            return false;
        }

        if (!containsRequiredCharacters(password)) {
            passwordsNotMatchLabel.setText(
                    "Password should contain uppercase letters,\n lowercase letters, "
                            + "digits and special characters");
            return false;
        }

        if (!password.equals(confirmPassword)) {
            passwordsNotMatchLabel.setText("Passwords do not match");
            return false;
        }

        return true;
    }

    /**
     * Checks if the entered email has a valid format.
     * @param email the email address entered by the user.
     * @return true, if the email is valid, and false otherwise.
     */
    private boolean checkEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@"
                + "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        Pattern p = Pattern.compile(emailRegex);
        if (email == null || !p.matcher(email).matches()) {
            passwordsNotMatchLabel.setText("Email address is not valid");
            return false;
        }
        return true;
    }

    // Main Lobby Scene Functions
    /**
     * Sets the avatar circle style using a gradient based on usernames.
     * @param circle the avatar circle node
     */
    private void setCircleFill(Circle circle, Account account) {
        String hue = ColorGenerator.hexForName(account.getFirstName());
        String complement = ColorGenerator.hexForName(account.getLastName());

        String gradient = String.format(
                "linear-gradient(from 80%% 0%% to 0%% 100%%, %s 0%%, %s 100%%);", hue, complement
        );

        circle.setStyle(
                "-fx-stroke: #cacaca;"
                        + "    -fx-fill: " + gradient
                        + "    -fx-stroke-width: 4px;"
        );
    }

    /**
     * Toggles the visibility of the side menu using a sliding animation.
     * If the menu is currently visible, it slides out; otherwise, it slides in.
     * @param event the action event triggered by a button press
     */
    @FXML
    public void revealMenu(ActionEvent event) {
        if (isMenuRevealed) {
            SlideFX.slideOut(sideMenu, 100);
            isMenuRevealed = false;
        } else {
            SlideFX.slideIn(sideMenu, 100);
            isMenuRevealed = true;
        }
    }

    /**
     * Method for setting the main scene of the app.
     * @throws IOException for any exception
     */
    public void goToMainScene() throws IOException {
        changeScene("MainLobby", "MainStyles");
        this.stage.show();
        addressID.setText(account.getApartmentId());
        setCircleFill(avatarCircle, account);
        String initials = "" + account.getFirstName().charAt(0) + account.getLastName().charAt(0);
        initials = initials.toUpperCase();
        avatar.setText(initials);
        loadChoreWorkspace();

        Node choreButton = scene.lookup("#toChores");
        Node groceryButton = scene.lookup("#toGroceryList");
        Node walletButton = scene.lookup("#toWallet");
        Node apartmentButton = scene.lookup("#toApartment");

        if (choreButton instanceof Button chore
            && groceryButton instanceof Button grocery
            && walletButton instanceof Button wallet
            && apartmentButton instanceof Button apartmentList) {

            chore.setDisable(true);

            chore.setOnAction(event -> {
                wallet.setDisable(false);
                apartmentList.setDisable(false);
                grocery.setDisable(false);
                chore.setDisable(true);
                loadChoreWorkspace();
            });

            grocery.setOnAction(event -> {
                wallet.setDisable(false);
                apartmentList.setDisable(false);
                grocery.setDisable(true);
                chore.setDisable(false);
                loadGroceryList();
            });

            wallet.setOnAction(event -> {
                wallet.setDisable(true);
                apartmentList.setDisable(false);
                grocery.setDisable(false);
                chore.setDisable(false);
            });

            apartmentList.setOnAction(event -> {
                wallet.setDisable(false);
                apartmentList.setDisable(true);
                grocery.setDisable(false);
                chore.setDisable(false);
                loadApartmentDetails();
            });
        }
    }

    /// Apartment details Functions

    private void loadApartmentDetails() {
        // 1. Inject the FXML VBox layout into the target anchor pane
        workspace.getChildren().clear();
        FxmlUtils.injectFXMLIntoAnchorPane("ApartmentDetails", workspace, this, 50, 100);

        // 3. Wire logic
        if (apartmentSpace != null) {
            populateTenants(apartmentSpace, apartment.getTenants());
        }
    }

    private void populateTenants(VBox container, List<Account> tenants) {
        container.getChildren().clear();

        for (Account tenant : tenants) {
            HBox card = createTenantCard(tenant);
            container.getChildren().add(card);
        }
    }

    private HBox createTenantCard(Account account) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml-files/Tenant.fxml"));
            loader.setController(this); // shared controller
            HBox card = loader.load();

            // You can now grab nodes from the namespace:
            Map<String, Object> namespace = loader.getNamespace();

            Label name = (Label) namespace.get("nameLabel");
            if (name != null) {
                name.setText(account.getFirstName() + " " + account.getLastName());
            }

            Label initials = (Label) namespace.get("avatar");
            if (initials != null) {
                initials.setText(account.getFirstName().charAt(0)
                        + "" + account.getLastName().charAt(0));
            } else {
                System.err.println("⚠ Could not find Label with fx:id=\"avatar\" in namespace.");
            }

            Label date = (Label) namespace.get("joinDate");
            if (date != null) {
                date.setText(account.getJoinDate().toString());
            }

            Circle avatar = (Circle) namespace.get("avatarCircle");
            if (avatar != null) {
                setCircleFill(avatar, account);
            }

            card.setId("tenant-" + account.getEmail());
            return card;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load Tenant.fxml", e);
        }
    }

    /// Other Functions

    /**
     * Method for going to the Grocery List scene after pressing the button.
     * @throws IOException for any exceptions
     */
    private void loadGroceryList() {
        // 1. Inject the FXML VBox layout into the target anchor pane
        workspace.getChildren().clear();
        FxmlUtils.injectFXMLIntoAnchorPane("GroceryList", workspace, this, 50, 100);
        FxmlUtils.injectFXMLIntoAnchorPane("GroceryCategories", workspace, this, 50, 370);
        List<List<String>> rows = CSVUtils.readCSV("local/GroceryList.csv");
        // 3. Wire logic
        if (grocerySpace != null) {
            populateGroceries(grocerySpace, rows);
        }
    }

    private void populateGroceries(VBox container, List<List<String>> rows) {
        container.getChildren().clear();
        for (List<String> row : rows) {
            HBox card = createGroceryCard(row.get(0), Boolean.parseBoolean(row.get(1)));
            container.getChildren().add(card);
        }
    }

    private HBox createGroceryCard(String item, boolean taken) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml-files/Grocery.fxml"));
            loader.setController(this); // shared controller
            HBox card = loader.load();

            Label itemLabel = (Label) card.lookup("#groceryNameLabel");
            if (itemLabel != null) {
                itemLabel.setText(item);
            }

            CheckBox checkbox = (CheckBox) card.lookup("#takenOrNotLabel");
            if (checkbox != null) {
                checkbox.setSelected(taken);
            }

            card.setId("grocery-" + item);
            return card;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load Tenant.fxml", e);
        }
    }

    /**
     * Goes to the main scene after pressing the back button from the Chore and Grocery scenes.
     * @param event for the button press event
     * @throws IOException for any exceptions
     */
    public void backButtonPressed(ActionEvent event) throws IOException {
        changeScene("MainLobby", "MainStyles");
        stage.show();
    }

    /**
     * Opens a new window for adding a chore by loading the AddChore.fxml layout.
     * The current apartment context is passed to the form via the shared controller.
     * Also sets up a listener to refresh the chore list in the main view when the window is closed.
     * @param event the action event triggered by pressing the "Add Chore" button
     * @throws IOException if the FXML or CSS file fails to load
     */
    @FXML
    public void addChoreButtonPressed(ActionEvent event) throws IOException {
        // Set currentApartment to the apartment instance
        this.currentApartment = this.apartment;

        Stage addChoreStage = new Stage();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml-files/AddChore.fxml"));
        // Set the controller to this instance
        loader.setController(this);
        Parent root = loader.load();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(Objects.requireNonNull(getClass()
                .getResource("/css-files/AddChoreAndGrocery.css")).toExternalForm());
        addChoreStage.setScene(scene);
        addChoreStage.setTitle("Add Chore");
        addChoreStage.setResizable(false);
        addChoreStage.getIcons().add(new Image("/Images/roomies-logo.png"));

        // Add a listener to refresh the chore list when the window is closed
        addChoreStage.setOnHidden(e -> {
            try {
                // Refresh the chore list
                if (choreSpace != null) {
                    populateChoreList(choreSpace, apartment.getChores());
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        addChoreStage.show();
    }

    // deprecated

    /**
     * Retrieves all the values of the fields the user filled up when trying to create a chore.
     * Also, it handles errors such as IllegalArgument when the
     * user inputs wrong things, and saves the created chore (if its legal)
     * into the mock database.
     * @param actionEvent for the button press event
     * @throws IOException for any exception that can occur
     */
    public void addButtonPressedForChore(ActionEvent actionEvent) throws IOException {
        try {
            String apartmentId = currentApartment.getApartmentID();
            String name = choreNameField.getText();
            int difficulty = difficultyBox.getValue();
            String description = descriptionField.getText();
            Account assignedTenant = assignedTenantField.getValue();
            int daysToReset = Integer.parseInt(daysToResetField.getText());
            boolean recurrent = recurrentField.isSelected();
            LocalDate deadline = deadlineField.getValue();

            currentApartment.getChoreManager().createAndAddChore(
                    apartmentId,
                    name,
                    difficulty,
                    description,
                    assignedTenant,
                    daysToReset,
                    deadline,
                    recurrent);

        } catch (IllegalArgumentException e) {
            showError("Invalid chore input: " + e.getMessage());
        } catch (Exception e) {
            showError("Unexpected error: " + e.getMessage());
        }

        //close current window
        Stage currentStage = (Stage)
                ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.close();
    }

    /**
     * This method is used in addButtonPressedForChore.
     * Pops up an error message when the user inputs illegal arguments
     * while trying to create a chore
     * @param message to show the corresponding error that happened
     */
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Method for opening a new window when adding a new grocery.
     * @param event         for the button press event
     * @throws IOException  for any exceptions
     */
    @FXML
    public void addGroceryButtonPressed(ActionEvent event) throws IOException {

        Stage addGroceryStage = new Stage();
        Parent root = FXMLLoader.load(Objects
                .requireNonNull(getClass().getResource("/fxml-files/AddGrocery.fxml")));
        Scene scene = new Scene(root);
        scene.getStylesheets().add(Objects.requireNonNull(getClass()
                .getResource("/css-files/AddChoreAndGrocery.css")).toExternalForm());
        addGroceryStage.setScene(scene);
        addGroceryStage.setTitle("Add Grocery");
        addGroceryStage.setResizable(false);
        addGroceryStage.getIcons().add(new Image("/Images/roomies-logo.png"));
        addGroceryStage.show();
    }

    /**
     * Updates the address label with the user's apartment ID.
     */
    public void updateAddress() {
        addressID.setText(account.getApartmentId());
    }
}
