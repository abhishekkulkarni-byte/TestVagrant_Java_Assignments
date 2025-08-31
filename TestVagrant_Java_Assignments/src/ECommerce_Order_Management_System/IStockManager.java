// IStockManager.java
// Interface for stock management (ISP: Interface Segregation Principle)

public interface IStockManager {
    boolean checkStock(int quantity);
    void updateStock(int quantity);
}