package src;

import java.io.*;
import java.util.*;

public class ExpenseTracker {
    private List<Expense> expenses = new ArrayList<>();
    private static final String FILE_NAME = "expenses.txt";

    public void addExpense(Expense expense) {
        expenses.add(expense);
        saveToFile(expense);
    }

    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    public double calculateTotal() {
        return expenses.stream().mapToDouble(Expense::getAmount).sum();
    }

    public void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    double amount = Double.parseDouble(parts[2].replace("$", "").trim());
                    String category = parts[1].trim();
                    String note = parts[3].trim();
                    expenses.add(new Expense(amount, category, note));
                }
            }
        } catch (IOException e) {
            System.out.println("No saved data found.");
        }
    }

    private void saveToFile(Expense expense) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(expense.toString());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving expense: " + e.getMessage());
        }
    }
}
