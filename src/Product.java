import java.io.Serializable;

public class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String category;
    private double price;
    private int quantity;

    private int totalSold = 0;
    private double totalRevenue = 0.0;

    public Product(String name, String category, double price, int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getTotalSold() {
        return totalSold;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void displayProduct() {
        System.out.println("Product Information");
        System.out.println("Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }

    public void sellProduct(int amount) {

        if (amount <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (amount > quantity) {
            System.out.println("Insufficient stock!");
            return;
        }

        quantity -= amount;

        double total = price * amount;

        totalSold += amount;
        totalRevenue += total;

        System.out.println("===== SALES RECEIPT =====");
        System.out.println("Product: " + name);
        System.out.println("Quantity sold: " + amount);
        System.out.println("Total: " + total);
        System.out.println("Remaining stock: " + quantity);
        System.out.println("=========================");
    }

    public void restockProduct(int amount) {

        if (amount <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        quantity += amount;

        System.out.println("Updated stock: " + quantity);
    }
}
