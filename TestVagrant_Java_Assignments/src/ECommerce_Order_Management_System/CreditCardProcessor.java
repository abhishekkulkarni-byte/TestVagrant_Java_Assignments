// CreditCardProcessor.java
// Implements IPaymentProcessor for credit card payments.
// Demonstrates OCP and LSP.

public class CreditCardProcessor implements IPaymentProcessor {
    @Override
    public boolean processPayment(double amount) {
        // Simulate credit card processing logic
        System.out.println("Processing credit card payment: $" + amount);
        // Assume success
        return true;
    }
}