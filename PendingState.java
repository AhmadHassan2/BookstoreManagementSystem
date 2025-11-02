// bookstoreapp/state/PendingState.java
package bookstoreapp;
// Class that represents a pending transaction (state)
public class PendingState implements TransactionState {
    @Override
// Process transaction
    public void process(Transaction transaction) {
        // Calculate cost and transition to CompletedState
        transaction.setState(new CompletedState());
    }

    @Override
    public String getStatusName() {
        return "Pending";
    }
}
