package bookstoreapp;


// Customer class with a username, password, points and state
public class Customer {
    private String username;
    private String password;
    private int points;
    private CustomerState state;

    // Constructor that initializes a customer with a default state and 0 points
    public Customer(String username, String password) {
        this.username = username;
        this.password = password;
        this.points = 0;
        this.state = new SilverState(this);
    }

    // Method used to add points to account
    public void addPoints(int points) {
        this.points += points;
        updateStatus();
    }

    // Method to redeem points while making sure they aren't less then 0
    public void redeemPoints(int points) {
        this.points = Math.max(0, this.points - points);
        updateStatus();
    }

    // Method to update the status of customer
    private void updateStatus() {
        state.updateStatus();
    }

    // Applying a discount based on the membership state
    public double applyDiscount(double amount) {
        return state.applyDiscount(amount);
    }

    // Getter methods to access data 
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getPoints() {
        return points;
    }

    public String getStatus() {
        return state.getStatusName();
    }

    // Setter methods to modify
    public void setPoints(int points) {
        this.points = points;
    }

    public void setState(CustomerState state) {
        this.state = state;
    }

    // Override equals method to compare customers based on username
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Customer other = (Customer) obj;
        return username.equals(other.username);
    }
}

