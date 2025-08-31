// Product.java
// Represents an item available for purchase.
// Demonstrates SRP (Single Responsibility Principle) and ISP (Interface Segregation Principle).

public class Product implements IStockManager {
    private String name;
    private double price;
    private int stock;

    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getDetails() {
        return "Product[name=" + name + ", price=" + price + ", stock=" + stock + "]";
    }

    public double getPrice() {
        return price;
    }

    // IStockManager methods
    @Override
    public boolean checkStock(int quantity) {
        return stock >= quantity;
    }

    @Override
    public void updateStock(int quantity) {
        if (quantity > stock) {
            throw new IllegalArgumentException("Insufficient stock to update.");
        }
        stock -= quantity;
    }
}