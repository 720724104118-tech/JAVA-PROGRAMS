class PowerConsumer {

    // Static variable - common electricity rate
    static double pricePerUnit = 5.50;

    // Instance variables
    int consumerNumber;
    double unitsConsumed;

    // Constructor
    PowerConsumer(int number, double units) {
        consumerNumber = number;
        unitsConsumed = units;
    }

    // Calculate bill for individual consumer
    double calculateBill() {
        return unitsConsumed * pricePerUnit;
    }

    // Display consumer details
    void displayBill() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Price Per Unit: Rs. " + pricePerUnit);
        System.out.println("Total Bill: Rs. " + calculateBill());
        System.out.println("----------------------------");
    }

    // Static method to change electricity rate
    static void updateRate(double newRate) {
        pricePerUnit = newRate;
    }

    // Static method to calculate bill without creating an object
    static double calculateBillForUnits(double units) {
        return units * pricePerUnit;
    }
}

public class ElectricityBillManager {

    public static void main(String[] args) {

        // Creating three consumer objects
        PowerConsumer c1 = new PowerConsumer(101, 100);
        PowerConsumer c2 = new PowerConsumer(102, 150);
        PowerConsumer c3 = new PowerConsumer(103, 200);

        System.out.println("ELECTRICITY BILLING SYSTEM");
        System.out.println("============================");

        System.out.println("Initial Electricity Rate: Rs. 5.50");
        System.out.println();

        // Display bills using initial rate
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Updating electricity rate
        System.out.println("Revising Electricity Rate to Rs. 7.00");
        PowerConsumer.updateRate(7.00);

        System.out.println("============================");

        // Display updated bills
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Calculate bill without creating an object
        System.out.println("Bill without creating an object for 250 units: Rs. "
                + PowerConsumer.calculateBillForUnits(250));
    }
}
