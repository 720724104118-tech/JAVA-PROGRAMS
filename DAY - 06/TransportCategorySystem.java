class TransportUnit {

    static int totalVehicles = 0;

    String registrationNumber;
    String vehicleType;

    // Constructor
    TransportUnit(String regNo, String type) {
        registrationNumber = regNo;
        vehicleType = type;
        totalVehicles++;
    }

    // Display vehicle details
    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("----------------------------");
    }

    // Static method to get total vehicles
    static int getTotalVehicles() {
        return totalVehicles;
    }

    // Static method to compare categories
    static boolean compareCategory(TransportUnit v1, TransportUnit v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }
}

public class TransportCategorySystem {

    public static void main(String[] args) {

        // Creating four vehicle objects
        TransportUnit v1 = new TransportUnit("TN37AB1234", "Car");
        TransportUnit v2 = new TransportUnit("TN38CD5678", "Bike");
        TransportUnit v3 = new TransportUnit("TN39EF9012", "Car");
        TransportUnit v4 = new TransportUnit("TN40GH3456", "Truck");

        System.out.println("VEHICLE RENTAL MANAGEMENT SYSTEM");
        System.out.println("================================");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        // Display total vehicle count
        System.out.println("Total Registered Vehicles: "
                + TransportUnit.getTotalVehicles());

        System.out.println();

        // Compare vehicle categories
        System.out.println("CATEGORY COMPARISON");
        System.out.println("============================");

        System.out.println("Vehicle 1 and Vehicle 2: "
                + TransportUnit.compareCategory(v1, v2));

        System.out.println("Vehicle 1 and Vehicle 3: "
                + TransportUnit.compareCategory(v1, v3));

        System.out.println("Vehicle 2 and Vehicle 4: "
                + TransportUnit.compareCategory(v2, v4));
    }
}
