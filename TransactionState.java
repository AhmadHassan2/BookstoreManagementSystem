// bookstoreapp/state/TransactionState.java
package bookstoreapp;
// Interface representing state of the transaction
public interface TransactionState {
    void process(Transaction transaction); // Method to process transaction
    String getStatusName(); // Method to get name of the state of transaction
}
