// Main.java
// Sample interaction demonstrating the E-commerce Order Management System.

public class Main {
    public static void main(String[] args) {
        // Create products
        Product p1 = new Product("Laptop", 1200.0, 5);
        Product p2 = new Product("Smartphone", 800.0, 10);
        Product p3 = new Product("Headphones", 150.0, 20);

        // Create customer
        Customer customer = new Customer("Alice Johnson", "alice@example.com", "123 Main St, City");

        // Create order and add products
        Order order = new Order(customer);
        order.addProduct(p1, 2);
        order.addProduct(p2, 1);
        order.addProduct(p3, 3);

        // Choose payment processor (Credit Card, PayPal, or Bank Transfer)
        IPaymentProcessor paymentProcessor = new CreditCardProcessor();
        // IPaymentProcessor paymentProcessor = new PayPalProcessor();
        // IPaymentProcessor paymentProcessor = new BankTransferProcessor(); // Bonus

        // Create invoice generator
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        // Process order
        OrderProcessor orderProcessor = new OrderProcessor(invoiceGenerator);
        orderProcessor.processOrder(order, paymentProcessor);

        // Try to order more laptops than in stock to show stock check
        Order order2 = new Order(customer);
        order2.addProduct(p1, 10); // Only 3 left after previous order
        orderProcessor.processOrder(order2, new PayPalProcessor());
    }
}