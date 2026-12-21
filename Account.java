import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    // Private data members
    private int accountNumber;
    private String holderName;
    private double balance;

    // Transaction history
    private List<Transaction> transactions;

    // Constructor
    public Account(int accountNumber, String holderName, double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;

        if (balance < 0) {
            throw new IllegalArgumentException(
                "Balance cannot be negative"
            );
        }

        this.balance = balance;

        transactions = new ArrayList<>();
    }

    // Getter methods
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Abstract methods
    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    // Update balance
    protected void updateBalance(double newBalance) {
        this.balance = newBalance;
    }

    // Record transaction
    protected void recordTransaction(String type, double amount) {

        Transaction transaction =
            new Transaction(type, amount, balance);

        transactions.add(transaction);
    }

    // Display transaction history
    public void printStatement() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }
}