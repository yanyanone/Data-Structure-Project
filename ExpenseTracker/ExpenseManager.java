import java.util.*;

public class ExpenseManager {
    // Data Structure 1: List<T> - to store all expenses
    private List<Expense> expenses;

    // Data Structure 2: Map<TKey, TValue> - to categorize expenses by category
    private Map<String, List<Expense>> expensesByCategory;

    // Data Structure 3: Queue<T> - to track expense processing order
    private Queue<Expense> expenseQueue;

    private int nextId;

    public ExpenseManager() {
        this.expenses = new ArrayList<Expense>();
        this.expensesByCategory = new HashMap<String, List<Expense>>();
        this.expenseQueue = new LinkedList<Expense>();
        this.nextId = 1;
    }

    // Add a new expense
    public void addExpense(String description, double amount, String category) {
        Expense newExpense = new Expense(nextId++, description, amount, category, new Date());
        
        // Add to List
        expenses.add(newExpense);
        
        // Add to Map by category
        if (!expensesByCategory.containsKey(category)) {
            expensesByCategory.put(category, new ArrayList<Expense>());
        }
        this.expensesByCategory.get(category).add(newExpense);
        
        // Add to Queue for processing order
        expenseQueue.offer(newExpense);
        
        System.out.println("Expense added successfully: " + newExpense);
    }

    // Display all expenses using List
    public void displayAllExpenses() {
        System.out.println("\n=== All Expenses ===");
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        for (int i = 0; i < expenses.size(); i++) {
            System.out.println(expenses.get(i));
        }
    }

    // Display expenses by category using Map
    public void displayExpensesByCategory() {
        System.out.println("\n=== Expenses by Category ===");
        if (expensesByCategory.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        Set<String> categories = expensesByCategory.keySet();
        Iterator<String> categoryIterator = categories.iterator();
        
        while (categoryIterator.hasNext()) {
            String category = categoryIterator.next();
            List<Expense> categoryExpenses = expensesByCategory.get(category);
            
            System.out.println("\nCategory: " + category);
            double categoryTotal = 0;
            
            for (int i = 0; i < categoryExpenses.size(); i++) {
                Expense expense = categoryExpenses.get(i);
                System.out.println("  - " + expense);
                categoryTotal += expense.getAmount();
            }
            
            System.out.println("  Total: Php" + String.format("%.2f", categoryTotal));
        }
    }

    // Process expenses in order using Queue
    public void processExpenses() {
        System.out.println("\n=== Processing Expenses (in order added) ===");
        if (expenseQueue.isEmpty()) {
            System.out.println("No expenses to process.");
            return;
        }

        int processedCount = 0;
        double totalProcessed = 0;

        while (!expenseQueue.isEmpty()) {
            Expense expense = expenseQueue.poll();
            processedCount++;
            totalProcessed += expense.getAmount();
            System.out.println("Processing #" + processedCount + ": " + expense);
        }

        System.out.println("\nTotal processed: " + processedCount + " expenses, Amount: $" + 
            String.format("%.2f", totalProcessed));
    }

    // Calculate total expenses using List
    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < expenses.size(); i++) {
            total += expenses.get(i).getAmount();
        }
        return total;
    }

    // Get expense count
    public int getExpenseCount() {
        return expenses.size();
    }
}

