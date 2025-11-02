package bookstoreapp;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

// Class representing the login screen 
public class LoginScreen {
    private VBox view;
    
// Constructor for the login screen, setting up the UI
    public LoginScreen(Stage primaryStage, Bookstore bookstore) {
        // Title for the login screen
        Text title = new Text("Bookstore App Login");
        title.getStyleClass().add("header");
        
        // Username field
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.getStyleClass().add("text-field");

        // Password field
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.getStyleClass().add("text-field");

        // Login button
        Button loginButton = new Button("Login");
        loginButton.getStyleClass().add("button");
        // Error labels
        Label errorLabel = new Label();
        errorLabel.getStyleClass().add("error-label");
        // Vbox to hold form elements with spacing and allignment
        VBox form = new VBox(15);
        form.getStyleClass().add("container");
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(30));
        form.getChildren().addAll(
            title,
            new Label("Username:"),
            usernameField,
            new Label("Password:"),
            passwordField,
            loginButton,
            errorLabel
        );

        // Aligns the layout of login screen
        this.view = new VBox(form);
        this.view.setAlignment(Pos.CENTER);
        this.view.getStyleClass().add("root");
        
        // Loading the CSS file 
        loadCSS();
        
        loginButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();

            // If username or password are empty, show error message
            if (username.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Username and password are required");
                return;
            }

            // Checking if information is correct using authentication

            if (bookstore.authenticate(username, password)) {
                if (username.equals("admin") && password.equals("admin")) {
                    OwnerScreen ownerScreen = new OwnerScreen(primaryStage, bookstore);
                    primaryStage.getScene().setRoot(ownerScreen.getView());
                } else {
                    Customer customer = bookstore.findCustomer(username, password);
                    CustomerScreen customerScreen = new CustomerScreen(primaryStage, bookstore, customer);
                    primaryStage.getScene().setRoot(customerScreen.getView());
                }
            } else {
                errorLabel.setText("Invalid username or password");
            }
        });
    }
    
// Load CSS file which is used to edit the UI 
    private void loadCSS() {
        try {
            String css = getClass().getResource("style.css").toExternalForm();
            this.view.getStylesheets().add(css);
        } catch (NullPointerException e) {
            System.err.println("CSS file not found, using fallback styling");
            applyFallbackStyling();
        }
    }
    
    private void applyFallbackStyling() {
        this.view.setStyle("-fx-background-color: #f5f7fa;");
        this.view.lookup(".header").setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        this.view.lookup(".button").setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
    }
    
// Getter method to see the view of the login screen
    public VBox getView() {
        return view;
    }
}
