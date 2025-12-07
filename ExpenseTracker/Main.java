import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        
        while (running) {
            System.out.println("=== Expense Tracker ===");
            System.out.println("\nMenu:");
            System.out.println("1. Add Expense");
            System.out.println("2. Display All Expenses");
            System.out.println("3. Display Expenses by Category");
            System.out.println("4. Process Expenses (Queue)");
            System.out.println("5. Show Total");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter description: ");
                    String description = scanner.nextLine();
                    System.out.print("Enter amount: ");
                    try {
                        double amount = Double.parseDouble(scanner.nextLine());
                        System.out.print("Enter category: ");
                        String category = scanner.nextLine();
                        manager.addExpense(description, amount, category);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount entered.");
                    }
                    break;

                case "2":
                    manager.displayAllExpenses();
                    break;

                case "3":
                    manager.displayExpensesByCategory();
                    break;

                case "4":
                    manager.processExpenses();
                    break;

                case "5":
                    System.out.println("\nTotal Expenses: Php" + String.format("%.2f", manager.calculateTotal()));
                    System.out.println("Number of Expenses: " + manager.getExpenseCount());
                    break;

                case "6":
                    running = false;
                    System.out.println("Thank you for using Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }

        scanner.close();
    }
}

