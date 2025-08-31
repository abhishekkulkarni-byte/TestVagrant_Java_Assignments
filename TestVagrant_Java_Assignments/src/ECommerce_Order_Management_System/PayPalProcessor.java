// PayPalProcessor.java
// Implements IPaymentProcessor for PayPal payments.
// Demonstrates OCP and LSP.

public class PayPalProcessor implements IPaymentProcessor {
    @Override
    public boolean processPayment(double amount) {
        // Simulate PayPal processing logic
        System.out.println("Processing PayPal payment: $" + amount);
        // Assume success
        return true;
    }
}