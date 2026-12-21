public class CurrentAccount extends Account {

    private double overdraftLimit;

    // Constructor
    public CurrentAccount(int accountNumber, String holderName,
                          double balance, double overdraftLimit) {

        super(accountNumber, holderName, balance);

        if (overdraftLimit < 0) {
            throw new IllegalArgumentException(
                "Overdraft limit cannot be negative");
        }

        this.overdraftLimit = overdraftLimit;
    }

    // Deposit money
    @Override
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be positive");
        }

        updateBalance(getBalance() + amount);

        System.out.println("Amount deposited successfully.");
    }

    // Withdraw money
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be positive");
        }

        if (amount > getBalance() + overdraftLimit) {
            throw new InsufficientFundsException(
                "Insufficient balance!");
        }

        updateBalance(getBalance() - amount);

        System.out.println("Amount withdrawn successfully.");
    }

    // Display overdraft limit
    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}