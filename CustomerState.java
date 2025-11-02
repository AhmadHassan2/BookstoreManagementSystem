package bookstoreapp;

// Interface that represents different states of customer
public interface CustomerState {
    double applyDiscount(double amount); // Method to apply discount based on the current state
    void updateStatus(); // Updates the customer’s status based on the current state
    String getStatusName(); // Method to get the status name of the customer
}
