// bookstoreapp/state/CompletedState.java
package bookstoreapp;
// Class that represents a completed transaction (state)
public class CompletedState implements TransactionState {
    @Override
    public void process(Transaction transaction) {
        // Already completed so no further action
    }

    @Override
    public String getStatusName() {
        return "Completed";
    }
}
