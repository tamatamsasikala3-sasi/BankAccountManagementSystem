import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== BANK ACCOUNT SYSTEM =====");

        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        System.out.println("\nChoose Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");

        int choice = sc.nextInt();

        Account account;

        if (choice == 1) {
            account = new SavingsAccount(
                number, name, balance, 1000, 5
            );
        } else {
            account = new CurrentAccount(
                number, name, balance, 2000
            );
        }

        System.out.println("\n1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");

        System.out.print("Enter your choice: ");
        int option = sc.nextInt();

        try {
            if (option == 1) {
                System.out.print("Enter amount: ");
                account.deposit(sc.nextDouble());
            } else if (option == 2) {
                System.out.print("Enter amount: ");
                account.withdraw(sc.nextDouble());
            } else if (option == 3) {
                System.out.println("Balance: " + account.getBalance());
            } else {
                System.out.println("Invalid choice!");
            }

            System.out.println("Available Balance: "
                    + account.getBalance());

        } catch (IllegalArgumentException |
                 InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
