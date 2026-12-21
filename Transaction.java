import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private LocalDateTime date;
    private String type;
    private double amount;
    private double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.date = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public void displayTransaction() {

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("Date: " +
            date.format(formatter));

        System.out.println("Type: " + type);

        System.out.println("Amount: " + amount);

        System.out.println("Balance After: " + balanceAfter);

        System.out.println("---------------------------");
    }
}
