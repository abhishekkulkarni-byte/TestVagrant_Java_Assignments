// IPaymentProcessor.java
// Interface for payment processing (ISP: Interface Segregation Principle)

public interface IPaymentProcessor {
    boolean processPayment(double amount);
}