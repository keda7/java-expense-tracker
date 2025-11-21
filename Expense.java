package expensetracker;

import java.time.LocalDate;

public class Expense {
    private int id;
    private String description;
    private String category;
    private double amount;
    private LocalDate date;

    public Expense(int id, String description, String category, double amount, LocalDate date) {
        this.id = id;
        this.description = description;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    // Convert to CSV line
    public String toCsv() {
        // NOTE: To keep it simple, we avoid commas in fields
        return id + "," + description + "," + category + "," + amount + "," + date;
    }

    @Override
    public String toString() {
        return String.format(
            "ID: %d | Date: %s | Amount: %.2f | Category: %s | Description: %s",
            id, date, amount, category, description
        );
    }
}
