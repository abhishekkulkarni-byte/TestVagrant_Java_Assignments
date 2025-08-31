// BankTransferProcessor.java
// (Bonus) Implements IPaymentProcessor for Bank Transfer payments.
// Demonstrates OCP: can be added without modifying OrderProcessor.

public class BankTransferProcessor implements IPaymentProcessor {
    @Override
    public boolean processPayment(double amount) {
        // Simulate bank transfer logic
        System.out.println("Processing bank transfer payment: $" + amount);
        // Assume success
        return true;
    }
}