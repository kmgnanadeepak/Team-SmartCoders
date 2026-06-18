package project1;

public class Product {

    String name;
    int currentStock;
    int reorderLevel;
    int maxCapacity;

    public Product(String name, int currentStock,
                   int reorderLevel, int maxCapacity) {

        this.name = name;
        this.currentStock = currentStock;
        this.reorderLevel = reorderLevel;
        this.maxCapacity = maxCapacity;
    }
}