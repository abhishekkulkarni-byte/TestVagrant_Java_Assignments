// InvoiceGenerator.java
// Generates an invoice for the order.
// Demonstrates SRP.

public class InvoiceGenerator {
    public void generateInvoice(Order order) {
        System.out.println("==== Invoice ====");
        System.out.println(order.getCustomer().getContactInfo());
        for (Order.OrderItem item : order.getItems()) {
            System.out.println(item.getProduct().getDetails() + " x " + item.getQuantity());
        }
        System.out.println("Total Amount: $" + order.getTotalAmount());
        System.out.println("Payment Status: " + (order.isPaid() ? "Paid" : "Pending"));
        System.out.println("=================");
    }
}