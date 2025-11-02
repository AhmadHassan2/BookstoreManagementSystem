package bookstoreapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
// Class for CustomerManagementScreen
public class CustomerManagementScreen {
    private VBox view;
    
// Constructor for CustomerManagementScreen
    public CustomerManagementScreen(Stage primaryStage, Bookstore bookstore) {
        Text title = new Text("Customer Management");
        title.setFont(Font.font(20));
        // List for customer details
        ObservableList<String> customerItems = FXCollections.observableArrayList();
        for (Customer customer : bookstore.getCustomers()) {
            customerItems.add(String.format("%s (%d points, %s)", 
                customer.getUsername(), customer.getPoints(), customer.getStatus()));
        }
        // Displaying all customers in bookstore
        ListView<String> customerList = new ListView<>(customerItems);
        // Text inputs
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        
        TextField passwordField = new TextField();
        passwordField.setPromptText("Password");

        // Buttons created for different actions
        Button addButton = new Button("Add Customer");
        Button removeButton = new Button("Remove Selected");
        Button backButton = new Button("Back");

        // Label for errors
        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");
        
// Alignment and styling

        HBox inputBox = new HBox(10);
        inputBox.getChildren().addAll(usernameField, passwordField, addButton);
        
        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(removeButton, backButton);
        
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
            title,
            customerList,
            errorLabel,
            inputBox,
            buttonBox
        );
        
        this.view = layout;
        // Add Customer button event handler
        addButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();

// Checking if username and password are written
            if (username.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Username and password are required");
                return;
            }
            // Creates new customer object
            Customer newCustomer = new Customer(username, password);
// Checks if customer already exists in bookstore
            if (bookstore.getCustomers().contains(newCustomer)) {
                errorLabel.setText("Username already exists");
            } else {
                bookstore.addCustomer(newCustomer);
                customerItems.add(String.format("%s (%d points, %s)", 
                    username, 0, "Silver"));
                usernameField.clear();
                passwordField.clear();
                errorLabel.setText("");
            }
        });
        
      // Remove Selected button event handler
  removeButton.setOnAction(e -> {
            int selectedIndex = customerList.getSelectionModel().getSelectedIndex();
            if (selectedIndex >= 0) {
                bookstore.removeCustomer(bookstore.getCustomers().get(selectedIndex));
                customerItems.remove(selectedIndex);
            }
        });
        // Back button event handler
        backButton.setOnAction(e -> {
            OwnerScreen ownerScreen = new OwnerScreen(primaryStage, bookstore);
            primaryStage.getScene().setRoot(ownerScreen.getView());
        });
    }
    // Get view of screen
    public VBox getView() {
        return view;
    }
}
