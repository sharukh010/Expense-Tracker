package src;

import java.time.LocalDate;

public class Expense {
    private double amount;
    private String category;
    private String note;
    private LocalDate date;

    public Expense(double amount, String category, String note) {
        this.amount = amount;
        this.category = category;
        this.note = note;
        this.date = LocalDate.now();
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getNote() {
        return note;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return date + " | " + category + " | $" + amount + " | " + note;
    }
}
