package expensetracker;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {
    private List<Expense> expenses;
    private int nextId;

    public ExpenseManager() {
        this.expenses = new ArrayList<>();
        this.nextId = 1;
    }

    public void addExpense(String description, String category, double amount, LocalDate date) {
        Expense expense = new Expense(nextId++, description, category, amount, date);
        expenses.add(expense);
        System.out.println("✅ Expense added successfully with ID: " + expense.getId());
    }

    public void listAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("----- All Expenses -----");
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    public void listExpensesByCategory(String category) {
        boolean found = false;
        System.out.println("----- Expenses in category: " + category + " -----");
        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                System.out.println(e);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expenses found for this category.");
        }
    }

    public double getTotalAmount() {
        double total = 0.0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        return total;
    }

    public void saveToFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Expense e : expenses) {
                writer.println(e.toCsv());
            }
            System.out.println("💾 Expenses saved to file: " + fileName);
        } catch (IOException e) {
            System.out.println("Error while saving to file: " + e.getMessage());
        }
    }

    public void loadFromFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            // No existing file, nothing to load
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            expenses.clear();
            int maxId = 0;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                // id, description, category, amount, date
                if (parts.length != 5) continue;

                int id = Integer.parseInt(parts[0]);
                String description = parts[1];
                String category = parts[2];
                double amount = Double.parseDouble(parts[3]);
                LocalDate date = LocalDate.parse(parts[4]);

                expenses.add(new Expense(id, description, category, amount, date));
                if (id > maxId) {
                    maxId = id;
                }
            }

            nextId = maxId + 1;
            System.out.println("📂 Loaded " + expenses.size() + " expenses from file.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error while loading from file: " + e.getMessage());
        }
    }
}
