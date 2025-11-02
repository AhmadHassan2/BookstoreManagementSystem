package bookstoreapp;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

// Class for Owners screen in bookstore app
public class OwnerScreen {
    private VBox view;
    
// Constructor for the screens UI
    public OwnerScreen(Stage primaryStage, Bookstore bookstore) {
        Text title = new Text("Owner Dashboard");
        title.getStyleClass().add("header");
        // Managing books button
        Button booksButton = new Button("Manage Books");
        booksButton.getStyleClass().add("button");
        // Managing customers button
        Button customersButton = new Button("Manage Customers");
        customersButton.getStyleClass().add("button");
        // Logout from Owners account button
        Button logoutButton = new Button("Logout");
        logoutButton.getStyleClass().add("button");
        // Aligning UI
        VBox layout = new VBox(20);
        layout.getStyleClass().add("container");
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.getChildren().addAll(
            title,
            booksButton,
            customersButton,
            logoutButton
        );
        // Aligning layout 
        this.view = new VBox(layout);
        this.view.setAlignment(Pos.CENTER);
        this.view.getStyleClass().add("root");
        
        // Loading CSS file
        loadCSS();
        
        booksButton.setOnAction(e -> {
// Creating a screen to manage books and being able to switch to it 
            BookManagementScreen bookScreen = new BookManagementScreen(primaryStage, bookstore);
            primaryStage.getScene().setRoot(bookScreen.getView());
        });
        
        customersButton.setOnAction(e -> {
// Creating a screen to manage customers and being able to switch to it
            CustomerManagementScreen customerScreen = new CustomerManagementScreen(primaryStage, bookstore);
            primaryStage.getScene().setRoot(customerScreen.getView());
        });
        
        logoutButton.setOnAction(e -> {
// Switching back to login screen
            LoginScreen loginScreen = new LoginScreen(primaryStage, bookstore);
            primaryStage.getScene().setRoot(loginScreen.getView());
        });
    }
    
// Loading the CSS file method
    private void loadCSS() {
        try {
            String css = getClass().getResource("style.css").toExternalForm();
            this.view.getStylesheets().add(css);
        } catch (NullPointerException e) {
            System.err.println("CSS file not found, using fallback styling");
            applyFallbackStyling();
        }
    }
    // if CSS file is not found, then use fallback styling
    private void applyFallbackStyling() {
        this.view.setStyle("-fx-background-color: #f5f7fa;");
        this.view.lookup(".header").setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        this.view.lookup(".button").setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
    }
    // Getter method to get the view of the Owners screen
    public VBox getView() {
        return view;
    }
}
