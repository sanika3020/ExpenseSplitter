import java.time.LocalDate;

public class Expense {
    private final Participant payer;
    private final double amount;
    private final String description;
    private final LocalDate date;

    public Expense(Participant payer, double amount, String description, LocalDate date) {
        this.payer = payer;
        this.amount = amount;
        this.description = description;
        this.date = date;
    }

    public Participant getPayer() {
        return payer;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }
}
