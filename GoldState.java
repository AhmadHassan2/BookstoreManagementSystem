package bookstoreapp;

// Class that represents the Gold state of a customer
public class GoldState implements CustomerState {
    private Customer customer;
   
// Constructors that initializes the Gold state
 
    public GoldState(Customer customer) {
        this.customer = customer;
    }
    
// Applies discount based on the Gold state (10%)
    @Override
    public double applyDiscount(double amount) {
        return amount * 0.9;
    }
    
// Updates customer’s status if points drop below 1000, gets changed to Silver state
    @Override
    public void updateStatus() {
        if (customer.getPoints() < 1000) {
            customer.setState(new SilverState(customer));
        }
    }
    
// Returns name of customer state
    @Override
    public String getStatusName() {
        return "Gold";
    }
}
