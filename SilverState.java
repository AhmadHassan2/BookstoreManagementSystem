package bookstoreapp;


// Class that represents the Silver state of customer
public class SilverState implements CustomerState {
    private Customer customer;
    
// Constructor that initializes the Silver state of customer
    public SilverState(Customer customer) {
        this.customer = customer;
    }
    
// Applies discount for the Silver state 
    @Override
    public double applyDiscount(double amount) {
        return amount;
    }
    
// Updates status of state if points are greater than or equal to 1000, state changes to Gold
    @Override
    public void updateStatus() {
        if (customer.getPoints() >= 1000) {
            customer.setState(new GoldState(customer));
        }
    }
    
// Returns the name of the current state
    @Override
    public String getStatusName() {
        return "Silver";
    }
}
