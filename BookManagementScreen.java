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
// Class for BookManagementScreen
public class BookManagementScreen {
    private VBox view;
    
// Constructor for screen
    public BookManagementScreen(Stage primaryStage, Bookstore bookstore) {
        Text title = new Text("Book Management");
        title.setFont(Font.font(20));
        // List to store book names
        ObservableList<String> bookItems = FXCollections.observableArrayList();
        for (Book book : bookstore.getBooks()) {
            bookItems.add(book.toString());
        }
        // Displays all books in the bookstore
        ListView<String> bookList = new ListView<>(bookItems);
        // Input new book’s name and price
        TextField nameField = new TextField();
        nameField.setPromptText("Book Name");
        
        TextField priceField = new TextField();
        priceField.setPromptText("Price");
        
// Buttons for different actions
        Button addButton = new Button("Add Book");
        Button removeButton = new Button("Remove Selected");
        Button backButton = new Button("Back");

// Label for error messages
        
        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");
        
// Allignment
        HBox inputBox = new HBox(10);
        inputBox.getChildren().addAll(nameField, priceField, addButton);
        
        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(removeButton, backButton);
        
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
            title,
            bookList,
            errorLabel,
            inputBox,
            buttonBox
        );
        
        this.view = layout;
        // Add Book button event handler
        addButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            String priceText = priceField.getText().trim();

// Checks if both name and price fields have something written
            if (name.isEmpty() || priceText.isEmpty()) {
                errorLabel.setText("Name and price are required");
                return;
            }
            
            try {
                double price = Double.parseDouble(priceText);
                if (price <= 0) throw new NumberFormatException();


// New book object
                
                Book newBook = new Book(name, price);
// Checks if book already exists
                if (bookstore.getBooks().contains(newBook)) {
                    errorLabel.setText("Book already exists"); // Error if so
                } else {
// Add book to list
                    bookstore.addBook(newBook);
                    bookItems.add(newBook.toString());
                    nameField.clear();
                    priceField.clear();
                    errorLabel.setText("");
                }
            } catch (NumberFormatException ex) {
                errorLabel.setText("Price must be a positive number"); // Error for invalid price input
            }
        });
        // Remove Selected button error handler
        removeButton.setOnAction(e -> {
            int selectedIndex = bookList.getSelectionModel().getSelectedIndex();
            if (selectedIndex >= 0) { // Remove the selected book from store
                bookstore.removeBook(bookstore.getBooks().get(selectedIndex));
                bookItems.remove(selectedIndex);
            }
        });
        // Back button error handler which navigates to owner screen
        backButton.setOnAction(e -> {
            OwnerScreen ownerScreen = new OwnerScreen(primaryStage, bookstore);
            primaryStage.getScene().setRoot(ownerScreen.getView());
        });
    }
    // Get of screen
    public VBox getView() {
        return view;
    }
}
