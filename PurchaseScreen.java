// bookstoreapp/view/PurchaseScreen.java
package bookstoreapp;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
// Class for PurchaseScreen
public class PurchaseScreen {
    private VBox view;
    
// Constructor for PurchaseScreen
    public PurchaseScreen(Stage primaryStage, Bookstore bookstore, Customer customer, Transaction transaction) {
        transaction.process(); // Process the transaction
        
        Text title = new Text("Purchase Summary");
        title.setFont(Font.font(20));
        
// Labels which show information about purchases that take place
        Label costLabel = new Label(String.format("Total Cost: $%.2f", transaction.getTotalCost()));
        Label pointsLabel = new Label(String.format("Points: %d", customer.getPoints()));
        Label statusLabel = new Label(String.format("Status: %s", customer.getStatus()));
        Label transactionStatus = new Label(String.format("Transaction Status: %s", transaction.getStatus()));

// Alignment and styling
        
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(
            title,
            costLabel,
            pointsLabel,
            statusLabel,
            transactionStatus,
            new Button("Back") {{
                setOnAction(e -> {
                    CustomerScreen customerScreen = new CustomerScreen(primaryStage, bookstore, customer);
                    primaryStage.getScene().setRoot(customerScreen.getView());
                });
            }}
        );
        
        this.view = layout;
    }
    // Get view of screen
    public VBox getView() {
        return view;
    }
}

