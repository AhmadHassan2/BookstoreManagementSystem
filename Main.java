package bookstoreapp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application { // Main class extends the JavaFX application
    @Override
    public void start(Stage primaryStage) {
        // creating instance of bookstore that manages books and data
        Bookstore bookstore = new Bookstore();
        bookstore.loadData();

        // Creating a login screen
        LoginScreen loginScreen = new LoginScreen(primaryStage, bookstore);
        Scene scene = new Scene(loginScreen.getView(), 400, 300); // setting the size of view

        // Title of login window for GUIi
        primaryStage.setTitle("Bookstore App");
        primaryStage.setScene(scene);
        primaryStage.show();
        
        primaryStage.setOnCloseRequest(e -> {
            bookstore.saveData(); // this saves and updates data
        });
    }
    // Launches the JavaFX application
    public static void main(String[] args) {
        launch(args);
    }
}

