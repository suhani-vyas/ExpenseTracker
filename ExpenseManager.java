
import java.util.ArrayList;
import java.util.HashMap;
public class ExpenseManager {
    private ArrayList<Expense> expenses = new ArrayList<>();
    public void addExpense(Expense expense) {
        expenses.add(expense);
        System.out.println("Expense added successfully!");
    }
        public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        for (Expense e : expenses) {
            e.displayExpense();
        }
    }
    public void calculateTotal() {
        double total = 0;
        for (Expense e : expenses) {
            total = total + e.getAmount();
        }
        System.out.println("Total Expenses: Rs. " + total);
    }
    public void categorySummary() {
        HashMap<String, Double> map = new HashMap<>();
        for (Expense e : expenses) {
            String category = e.getCategory();
            double amount = e.getAmount();
            if (map.containsKey(category)) {
                map.put(category, map.get(category) + amount);
            } else {
                map.put(category, amount);
            }
        }

        System.out.println("\nCategory-wise Expenses:");

        for (String category : map.keySet()) {
            System.out.println(category + ": Rs. " + map.get(category));
        }
    }
    public void deleteExpense(int id) {
        boolean found = false;
        for (int i = 0; i < expenses.size(); i++) {
            if (expenses.get(i).getId() == id) {
                expenses.remove(i);
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Expense deleted successfully!");
        } else {
            System.out.println("Expense ID not found.");
        }
    }
}
