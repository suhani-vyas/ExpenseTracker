
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();
        int id = 1;
        int choice;
        do {
            System.out.println("\nEXPENSE TRACKER");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Calculate Total Expenses");
            System.out.println("4. Category-wise Summary");
            System.out.println("5. Delete Expense");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    double amount = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter description: ");
                    String description = sc.nextLine();

                    Expense expense = new Expense(
                        id, amount, category, description
                    );

                    manager.addExpense(expense);
                    id++;

                    break;

                case 2:

                    manager.viewExpenses();
                    break;

                case 3:

                    manager.calculateTotal();
                    break;

                case 4:

                    manager.categorySummary();
                    break;

                case 5:
                    System.out.print("Enter expense ID to delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    manager.deleteExpense(deleteId);
                    break;
                case 6:
                    System.out.println("Thank you for using Expense Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
        sc.close();
    }
}
