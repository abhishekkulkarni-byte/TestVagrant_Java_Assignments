// Order.java
// Represents an order containing multiple products.
// Demonstrates SRP.

import java.util.*;

public class Order {
    private Customer customer;
    private List<OrderItem> items;
    private boolean isPaid;

    public Order(Customer customer) {
        this.customer = customer;
        this.items = new ArrayList<>();
        this.isPaid = false;
    }

    public void addProduct(Product product, int quantity) {
        items.add(new OrderItem(product, quantity));
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getTotalAmount() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }
        return total;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setPaid(boolean paid) {
        this.isPaid = paid;
    }

    public boolean isPaid() {
        return isPaid;
    }

    // Nested class for order line item
    public static class OrderItem {
        private Product product;
        private int quantity;

        public OrderItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }
        public Product getProduct() {
            return product;
        }
        public int getQuantity() {
            return quantity;
        }
    }
}