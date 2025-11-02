// bookstoreapp/Transaction.java
package bookstoreapp;


import java.util.Date;
import java.util.List;

// Variables initialized related to transaction
public class Transaction {
    private Customer customer;
    private List<Book> books;
    private Date date;
    private boolean redeemPoints;
    private double totalCost;
    private TransactionState state;

// Constructor that initializes the transaction variables 
    public Transaction(Customer customer, List<Book> books, boolean redeemPoints) {
        this.customer = customer;
        this.books = books;
        this.date = new Date();
        this.redeemPoints = redeemPoints;
        this.state = new PendingState();
        this.totalCost = calculateTotalCost();
    }

// Method used to process the transaction depending on the state
    public void process() {
        state.process(this);
    }

// Method used to calculate the cost of the transaction and accounting for any discounts or points redeemed
    private double calculateTotalCost() {
        double baseCost = books.stream().mapToDouble(Book::getPrice).sum();
        double discountedCost = customer.applyDiscount(baseCost);
        
// If points are redeemed, the discount is calculated
        if (redeemPoints) {
            int pointsToRedeem = customer.getPoints();
            double discountAmount = pointsToRedeem / 100.0;

            // If the points redeemed are greater then or equal to the discounted cost, redeem all of the points

            if (discountAmount >= discountedCost) {
                customer.redeemPoints((int)(discountedCost * 100));
                return 0; // Transaction is free
            } else {
                customer.redeemPoints(pointsToRedeem);
                return discountedCost - discountAmount; // The discounted price
            }
        }
        
// If there are no points redeemed, add points to the customers account
        customer.addPoints((int)(discountedCost * 10));
        return discountedCost;
    }

    // Getter and setter methods 
    public void setState(TransactionState state) { this.state = state; }
    public String getStatus() { return state.getStatusName(); }
    public double getTotalCost() { return totalCost; }
    public Customer getCustomer() { return customer; }
    public List<Book> getBooks() { return books; }
    public Date getDate() { return date; }
    public boolean isRedeemPoints() { return redeemPoints; }
}
