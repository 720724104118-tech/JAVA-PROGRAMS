class Product {
    int id;
    String name;
    double price;

    // Constructor for Product
    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Calculate the original product price
    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    // Constructor for ElectronicProduct
    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {

        super(id, name, price);

        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    // Add 18% GST to the original price
    @Override
    double finalPrice() {
        double priceWithGST = super.finalPrice() * 1.18;
        return priceWithGST;
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;

    double exchangeDiscount;

    // Constructor for Smartphone
    Smartphone(int id, String name, double price,
               int warrantyMonths, String brand,
               int ram, int storage, int battery,
               double exchangeDiscount) {

        super(id, name, price, warrantyMonths, brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    // Apply exchange discount after adding GST
    @Override
    double finalPrice() {
        double priceAfterGST = super.finalPrice();

        // Subtract flat exchange discount
        return priceAfterGST - exchangeDiscount;
    }
}

public class OnlineShoppingManager {

    public static void main(String[] args) {

        Smartphone phone = new Smartphone(
            101,
            "Samsung Galaxy",
            30000,
            12,
            "Samsung",
            8,
            128,
            5000,
            3000
        );

        System.out.println("===== SMARTPHONE DETAILS =====");

        System.out.println("Product ID: " + phone.id);
        System.out.println("Product Name: " + phone.name);
        System.out.println("Brand: " + phone.brand);
        System.out.println("Warranty: " + phone.warrantyMonths + " months");
        System.out.println("RAM: " + phone.ram + " GB");
        System.out.println("Storage: " + phone.storage + " GB");
        System.out.println("Battery: " + phone.battery + " mAh");

        System.out.println("Original Price: Rs. " + phone.price);

        System.out.println("Final Price: Rs. " + phone.finalPrice());
    }
}
