class InventoryProduct {

    // Common tax percentage for all products
    static double taxPercentage = 18.0;

    // Instance variables
    int productId;
    String productName;
    double price;

    // Constructor
    InventoryProduct(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Calculate final price
    double calculateFinalPrice() {
        return price + (price * taxPercentage / 100);
    }

    // Change common tax percentage
    static void changeTaxPercentage(double newTax) {
        taxPercentage = newTax;
        System.out.println("\nTax percentage changed to " + taxPercentage + "%");
    }

    // Calculate price without creating an object
    static double calculatePriceWithoutObject(double price) {
        return price + (price * taxPercentage / 100);
    }

    // Display product details
    void display() {
        System.out.println("\nProduct ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Original Price: Rs." + price);
        System.out.println("Final Price: Rs." + calculateFinalPrice());
    }
}

public class ProductInventory {

    public static void main(String[] args) {

        // Creating three product objects
        InventoryProduct p1 =
                new InventoryProduct(101, "Laptop", 50000);

        InventoryProduct p2 =
                new InventoryProduct(102, "Mobile", 20000);

        InventoryProduct p3 =
                new InventoryProduct(103, "Headphones", 3000);

        // Before changing tax
        System.out.println("===== BEFORE TAX REVISION =====");
        System.out.println("Current Tax: " +
                InventoryProduct.taxPercentage + "%");

        p1.display();
        p2.display();
        p3.display();

        // Changing tax percentage
        InventoryProduct.changeTaxPercentage(12);

        // After changing tax
        System.out.println("\n===== AFTER TAX REVISION =====");
        System.out.println("Current Tax: " +
                InventoryProduct.taxPercentage + "%");

        p1.display();
        p2.display();
        p3.display();

        // Static method without creating an object
        System.out.println("\n===== WITHOUT CREATING OBJECT =====");

        double amount = 10000;

        System.out.println("Original Price: Rs." + amount);

        System.out.println("Final Price: Rs." +
                InventoryProduct.calculatePriceWithoutObject(amount));
    }
}
