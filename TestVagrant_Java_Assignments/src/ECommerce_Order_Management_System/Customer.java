// Customer.java
// Represents a customer placing an order.
// Demonstrates SRP (Single Responsibility Principle).

public class Customer {
    private String name;
    private String email;
    private String address;

    public Customer(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public String getContactInfo() {
        return "Customer[name=" + name + ", email=" + email + ", address=" + address + "]";
    }

    public String getName() {
        return name;
    }
}