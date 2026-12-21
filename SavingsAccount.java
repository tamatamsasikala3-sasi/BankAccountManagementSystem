public class SavingsAccount extends Account {

    private double minimumBalance;
    private double interestRate;

    // Constructor
    public SavingsAccount(int accountNumber, String holderName,
                          double balance, double minimumBalance,
                          double interestRate) {

        super(accountNumber, holderName, balance);

        if (minimumBalance < 0 || balance < minimumBalance) {
            throw new IllegalArgumentException(
                "Initial balance must meet minimum balance");
        }

        if (interestRate < 0) {
            throw new IllegalArgumentException(
                "Interest rate cannot be negative");
        }

        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    // Deposit money
    @Override
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be positive");
        }

        updateBalance(getBalance() + amount);

        System.out.println("Amount deposited successfully");
    }

    // Withdraw money
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be positive");
        }

        if (getBalance() - amount < minimumBalance) {
            throw new InsufficientFundsException(
                "Minimum balance must be maintained");
        }

        updateBalance(getBalance() - amount);

        System.out.println("Amount withdrawn successfully");
    }

    // Calculate interest
    public void addInterest() {

        double interest = getBalance() * interestRate / 100;

        updateBalance(getBalance() + interest);

        System.out.println("Interest added: " + interest);
    }
}