class RentalVehicle {

    String registrationNumber;
    String brand;
    double rentPerDay;

    // Static block
    static {
        System.out.println("1. RentalVehicle Static Block");
    }

    // Default constructor
    RentalVehicle() {
        System.out.println("2. RentalVehicle Default Constructor");
        registrationNumber = "Not Assigned";
        brand = "Unknown";
        rentPerDay = 0;
    }

    // Parameterized constructor
    RentalVehicle(String registrationNumber, String brand, double rentPerDay) {
        System.out.println("3. RentalVehicle Parameterized Constructor");

        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    // Copy constructor
    RentalVehicle(RentalVehicle v) {
        System.out.println("4. RentalVehicle Copy Constructor");

        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;
    }

    double calculateRent(int days) {
        return rentPerDay * days;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
    }
}

class RentalCar extends RentalVehicle {

    int seats;
    boolean ac;

    static {
        System.out.println("5. RentalCar Static Block");
    }

    // Default constructor
    RentalCar() {
        super();
        System.out.println("6. RentalCar Default Constructor");

        seats = 0;
        ac = false;
    }

    // Parameterized constructor
    RentalCar(String registrationNumber, String brand,
              double rentPerDay, int seats, boolean ac) {

        super(registrationNumber, brand, rentPerDay);

        System.out.println("7. RentalCar Parameterized Constructor");

        this.seats = seats;
        this.ac = ac;
    }

    // Copy constructor
    RentalCar(RentalCar c) {
        super(c);

        System.out.println("8. RentalCar Copy Constructor");

        this.seats = c.seats;
        this.ac = c.ac;
    }

    // Calculate rent with 10% AC surcharge
    @Override
    double calculateRent(int days) {

        double total = rentPerDay * days;

        if (ac) {
            total = total + (total * 0.10);
        }

        return total;
    }

    @Override
    void display() {
        super.display();

        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class VehicleRentalSystem {

    public static void main(String[] args) {

        System.out.println("--- Creating First Car ---");

        RentalCar car1 = new RentalCar(
            "TN38AB1234", "Toyota", 2000, 5, true
        );

        System.out.println("\n--- First Car Details ---");
        car1.display();

        System.out.println("\nRent for 3 Days: Rs. " +
                           car1.calculateRent(3));

        System.out.println("\n--- Creating Placeholder Car ---");

        RentalCar car2 = new RentalCar();

        System.out.println("\n--- Placeholder Details ---");
        car2.display();

        System.out.println("\n--- Creating Clone for New Branch ---");

        RentalCar car3 = new RentalCar(car1);

        System.out.println("\n--- Cloned Car Details ---");
        car3.display();

        System.out.println("\nRent for 5 Days: Rs. " +
                           car3.calculateRent(5));
    }
}
