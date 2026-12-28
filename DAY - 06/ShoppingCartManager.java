class CustomerCart {

    // Static variable - common product count
    static int totalProducts = 0;

    // Instance variables
    String customerName;
    int cartProducts;

    // Constructor
    CustomerCart(String name) {
        customerName = name;
        cartProducts = 0;
    }

    // Method to add products
    void addProducts(int quantity) {

        cartProducts += quantity;
        totalProducts += quantity;

        System.out.println(quantity + " products added to "
                + customerName + "'s cart.");
    }

    // Display individual cart details
    void displayCart() {

        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartProducts);
        System.out.println("----------------------------");
    }

    // Static method to display overall product count
    static void displayTotalProducts() {

        System.out.println("Total Products Added Across All Carts: "
                + totalProducts);
    }
}

public class ShoppingCartManager {

    public static void main(String[] args) {

        // Creating three customer objects
        CustomerCart c1 = new CustomerCart("Arun");
        CustomerCart c2 = new CustomerCart("Priya");
        CustomerCart c3 = new CustomerCart("Divya");

        System.out.println("ONLINE SHOPPING CART SYSTEM");
        System.out.println("============================");

        // Adding products to different carts
        c1.addProducts(3);
        c1.addProducts(2);

        c2.addProducts(4);

        c3.addProducts(5);
        c3.addProducts(1);

        System.out.println("\nINDIVIDUAL CART DETAILS");
        System.out.println("============================");

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        // Display overall product count without an object
        CustomerCart.displayTotalProducts();
    }
}
