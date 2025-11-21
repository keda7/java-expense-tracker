package expensetracker;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ExpenseTrackerApp {

    private static final String DATA_FILE = "expenses.csv";

    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        manager.loadFromFile(DATA_FILE);

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next(); // clear invalid input
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addExpenseFlow(manager, scanner);
                    break;
                case 2:
                    manager.listAllExpenses();
                    break;
                case 3:
                    System.out.print("Enter category to filter: ");
                    String category = scanner.nextLine();
                    manager.listExpensesByCategory(category);
                    break;
                case 4:
                    double total = manager.getTotalAmount();
                    System.out.printf("💰 Total amount spent: %.2f%n", total);
                    break;
                case 5:
                    manager.saveToFile(DATA_FILE);
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.println();

        } while (choice != 5);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("===== Expense Tracker =====");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Expenses by Category");
        System.out.println("4. View Total Amount Spent");
        System.out.println("5. Save & Exit");
    }

    private static void addExpenseFlow(ExpenseManager manager, Scanner scanner) {
        System.out.print("Enter description (no commas): ");
        String description = scanner.nextLine();

        System.out.print("Enter category (e.g., Food, Travel, Bills): ");
        String category = scanner.nextLine();

        System.out.print("Enter amount: ");
        double amount;
        while (true) {
            try {
                amount = Double.parseDouble(scanner.nextLine());
                if (amount <= 0) {
                    System.out.print("Amount must be positive. Enter again: ");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.print("Invalid amount. Enter again: ");
            }
        }

        System.out.print("Enter date (yyyy-MM-dd), or press Enter for today: ");
        String dateInput = scanner.nextLine();
        LocalDate date;
        if (dateInput.isBlank()) {
            date = LocalDate.now();
        } else {
            try {
                date = LocalDate.parse(dateInput);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Using today's date.");
                date = LocalDate.now();
            }
        }

        manager.addExpense(description, category, amount, date);
    }
}
