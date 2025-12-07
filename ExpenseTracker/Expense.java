import java.util.Date;

public class Expense {
    private int id;
    private String description;
    private double amount;
    private String category;
    private Date date;

    public Expense(int id, String description, double amount, String category, Date date) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public Date getDate() {
        return date;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %s | %s | %s | $%.2f", 
            id, new java.text.SimpleDateFormat("yyyy-MM-dd").format(date), 
            category, description, amount);
    }
}

