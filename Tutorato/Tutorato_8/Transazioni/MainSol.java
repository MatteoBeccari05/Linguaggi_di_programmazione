import java.util.*;
import java.util.stream.*;

public class MainSol {
    public static void main(String[] args) {

        List<Transaction> transactions = Arrays.asList(
            new Transaction("TX-01", "Stipendio", 2400.00, true),
            new Transaction("TX-02", "Affitto", 850.00, false),
            new Transaction("TX-03", "Spesa alimentare", 145.50, false),
            new Transaction("TX-04", "Consulenza freelance", 600.00, true),
            new Transaction("TX-05", "Bollette", 180.25, false),
            new Transaction("TX-06", "Rimborso fiscale", 320.00, true),
            new Transaction("TX-07", "Abbonamento palestra", 55.00, false)
        );

        double netBalance = transactions.stream()
          .mapToDouble(tx -> tx.isIncome() ? tx.getAmount() : -tx.getAmount())
          .sum(); // oppure .reduce(0.0, Double::sum)
        System.out.printf("Saldo netto finale: €%.2f%n", netBalance);
    }
}

class Transaction {
    private String id;
    private String description;
    private double amount;
    private boolean income; // true = entrata (+), false = uscita (-)

    public Transaction(String id, String description, double amount, boolean income) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.income = income;
    }

    public String getId() { return id; }
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public boolean isIncome() { return income; }

    @Override
    public String toString() {
        String sign = income ? "+" : "-";
        return String.format("%s: %s (%s€%.2f)", id, description, sign, amount);
    }
}
