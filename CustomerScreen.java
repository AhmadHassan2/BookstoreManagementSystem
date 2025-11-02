package bookstoreapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.List;
import java.util.stream.Collectors;
// Class for Customers screen
public class CustomerScreen {
    private VBox view;

// Constructor for customers screen
    public CustomerScreen(Stage primaryStage, Bookstore bookstore, Customer customer) {
        // Header
        Text welcomeText = new Text(String.format(
            "Welcome %s. You have %d points. Your status is %s",
            customer.getUsername(), customer.getPoints(), customer.getStatus()));
        welcomeText.setFont(Font.font(16));

        // Book list label
        Label booksLabel = new Label("Available Books:");
// Error label if any errors are seen
        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");

// Creates list of available books in bookstore
        ObservableList<String> bookItems = FXCollections.observableArrayList();
        for (Book book : bookstore.getBooks()) {
            bookItems.add(book.toString());
        }

        ListView<String> bookList = new ListView<>(bookItems);
        bookList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        // Buttons created for different actions
        Button buyButton = new Button("Buy Selected");
        Button redeemButton = new Button("Redeem Points and Buy");
        Button logoutButton = new Button("Logout");

        // Layout
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(
            welcomeText,
            booksLabel,
            bookList,
            errorLabel,
            buyButton,
            redeemButton,
            logoutButton
        );

        // Applying CSS styling
        layout.setStyle("-fx-background-color: #f5f7fa;");
        welcomeText.setStyle("-fx-font-weight: bold; -fx-fill: #2c3e50;");
        booksLabel.setStyle("-fx-font-weight: bold;");
        buyButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
        redeemButton.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white;");
        logoutButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");

        this.view = layout;
   // Buy selected button event handler
     buyButton.setOnAction(e -> {
// Gets list of selected books
            List<String> selectedBooks = bookList.getSelectionModel().getSelectedItems();
            if (selectedBooks.isEmpty()) {
                errorLabel.setText("Please select at least one book"); // Error if no books are selected
                return;
            }

            List<Book> booksToBuy = bookstore.getBooks().stream()
                .filter(book -> selectedBooks.contains(book.toString()))
                .collect(Collectors.toList());
// Creates transaction for books that are selected
            Transaction transaction = new Transaction(customer, booksToBuy, false);
// Creates and navigates to purchase screen for payment
            PurchaseScreen purchaseScreen = new PurchaseScreen(primaryStage, bookstore, customer, transaction);
            primaryStage.getScene().setRoot(purchaseScreen.getView());
        });
// Redeem points and buy button handler
        redeemButton.setOnAction(e -> {
// Gets list of selected books
            List<String> selectedBooks = bookList.getSelectionModel().getSelectedItems();
            if (selectedBooks.isEmpty()) {
                errorLabel.setText("Please select at least one book"); // No books selected error
                return;
            }
// Filter books that are selected
            List<Book> booksToBuy = bookstore.getBooks().stream()
                .filter(book -> selectedBooks.contains(book.toString()))
                .collect(Collectors.toList());

// Create a transaction for selected books and redeem points
            Transaction transaction = new Transaction(customer, booksToBuy, true);
// Create and navigates to purchase screen for payment when using points
            PurchaseScreen purchaseScreen = new PurchaseScreen(primaryStage, bookstore, customer, transaction);
            primaryStage.getScene().setRoot(purchaseScreen.getView());
        });
// Logout button event handler
        logoutButton.setOnAction(e -> {
// Navigates to login screen when logging out
            LoginScreen loginScreen = new LoginScreen(primaryStage, bookstore);
            primaryStage.getScene().setRoot(loginScreen.getView());
        });
    }
// Gets view of customer screen
    public VBox getView() {
        return view;
    }
}
