// OrderProcessor.java
// Handles the processing of orders (OCP, LSP, DIP).
// Uses dependency injection for IPaymentProcessor and InvoiceGenerator.

import java.util.logging.Logger;

public class OrderProcessor {
    private Logger logger = Logger.getLogger(OrderProcessor.class.getName());
    private InvoiceGenerator invoiceGenerator;

    public OrderProcessor(InvoiceGenerator invoiceGenerator) {
        this.invoiceGenerator = invoiceGenerator;
    }

    // Process order via dependency injection for payment processor
    public void processOrder(Order order, IPaymentProcessor paymentProcessor) {
        logger.info("Processing order for customer: " + order.getCustomer().getName());

        // Stock check
        for (Order.OrderItem item : order.getItems()) {
            Product product = item.getProduct();
            int qty = item.getQuantity();
            if (!product.checkStock(qty)) {
                logger.warning("Insufficient stock for product: " + product.getDetails());
                System.out.println("Order failed: Insufficient stock for " + product.getDetails());
                return;
            }
        }

        // Payment processing
        double amount = order.getTotalAmount();
        logger.info("Attempting payment of $" + amount);
        boolean paymentSuccess = paymentProcessor.processPayment(amount);

        if (paymentSuccess) {
            // Update stock
            for (Order.OrderItem item : order.getItems()) {
                item.getProduct().updateStock(item.getQuantity());
            }
            order.setPaid(true);
            logger.info("Payment successful. Generating invoice.");
            invoiceGenerator.generateInvoice(order);
        } else {
            logger.warning("Payment failed.");
            System.out.println("Order failed: Payment was unsuccessful.");
        }
    }
}