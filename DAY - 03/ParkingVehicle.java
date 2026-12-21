class ParkingTicketSystem {

    String plate;
    String type;
    String ownerName;

    // Constructor 1
    ParkingTicketSystem(String plate) {
        this(plate, "Car", "Unknown");
    }

    // Constructor 2
    ParkingTicketSystem(String plate, String type) {
        this(plate, type, "Unknown");
    }

    // Constructor 3
    ParkingTicketSystem(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    // Copy constructor
    ParkingTicketSystem(ParkingTicketSystem v) {
        this.plate = v.plate;
        this.type = v.type;
        this.ownerName = v.ownerName;
    }

    void display() {
        System.out.println("Plate Number: " + plate);
        System.out.println("Vehicle Type: " + type);
        System.out.println("Owner Name: " + ownerName);
    }
}

class ParkingTicket {

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    ParkingTicketSystem vehicle;
    int extras;

    ParkingTicket(ParkingTicketSystem vehicle, int extras) {
        this.vehicle = vehicle;
        this.extras = extras;
    }

    // Select rate using ternary operator
    int getRate() {
        return vehicle.type.equalsIgnoreCase("Bike") ? 20 :
               vehicle.type.equalsIgnoreCase("Car") ? 50 :
               vehicle.type.equalsIgnoreCase("Truck") ? 80 : 40;
    }

    // Calculate extra charges using bitwise AND
    int getExtraFee() {
        int fee = 0;

        fee += (extras & VALET) != 0 ? 30 : 0;
        fee += (extras & COVERED) != 0 ? 20 : 0;
        fee += (extras & EV_CHARGING) != 0 ? 50 : 0;

        return fee;
    }

    // 1. Fee by hours
    long calculateFee(int hours) {
        return (long) getRate() * hours + getExtraFee();
    }

    // 2. Fee by minutes
    long calculateFee(long minutes) {
        long hours = minutes / 60;

        if (minutes % 60 != 0) {
            hours++;
        }

        return calculateFee((int) hours);
    }

    // 3. Fee by entry and exit times
    long calculateFee(long entryTime, long exitTime) {

        long duration = exitTime - entryTime;

        long minutes = duration / 60000;

        if (duration % 60000 != 0) {
            minutes++;
        }

        return calculateFee(minutes);
    }

    // 4. Fee with discount code
    long calculateFee(String discountCode, long minutes) {

        long fee = calculateFee(minutes);

        if (discountCode.equalsIgnoreCase("SAVE10")) {
            fee = (fee * 90 + 50) / 100;
        }
        else if (discountCode.equalsIgnoreCase("SAVE20")) {
            fee = (fee * 80 + 50) / 100;
        }

        return fee;
    }

    void displayTicket(long minutes) {

        System.out.println("\n----- PARKING TICKET -----");

        vehicle.display();

        System.out.println("Parking Duration: " + minutes + " minutes");
        System.out.println("Hourly Rate: Rs." + getRate());
        System.out.println("Extra Charges: Rs." + getExtraFee());
        System.out.println("Total Fee: Rs." + calculateFee(minutes));
    }
}

// Public class name matches ParkingVehicle.java
public class ParkingVehicle {

    public static void main(String[] args) {

        // Creating five vehicles

        ParkingTicketSystem v1 =
                new ParkingTicketSystem("TN01AB1234");

        ParkingTicketSystem v2 =
                new ParkingTicketSystem("TN02CD5678", "Bike");

        ParkingTicketSystem v3 =
                new ParkingTicketSystem("TN03EF9012", "Car", "Arun");

        ParkingTicketSystem v4 =
                new ParkingTicketSystem("TN04GH3456", "Truck", "Ravi");

        // Copy constructor
        ParkingTicketSystem v5 =
                new ParkingTicketSystem(v3);

        v5.plate = "TN05IJ7890";
        v5.ownerName = "Kumar";

        // Creating parking tickets

        ParkingTicket t1 = new ParkingTicket(v1, 0);

        ParkingTicket t2 =
                new ParkingTicket(v2, ParkingTicket.VALET);

        ParkingTicket t3 =
                new ParkingTicket(v3, ParkingTicket.COVERED);

        ParkingTicket t4 = new ParkingTicket(v4, 0);

        ParkingTicket t5 =
                new ParkingTicket(v5,
                        ParkingTicket.VALET |
                        ParkingTicket.COVERED |
                        ParkingTicket.EV_CHARGING);

        // Display five vehicles and their fees

        t1.displayTicket(60);
        t2.displayTicket(90);
        t3.displayTicket(180);
        t4.displayTicket(300);
        t5.displayTicket(120);

        // Demonstrating method overloading

        System.out.println("\n----- METHOD OVERLOADING -----");

        System.out.println("Fee by hours: Rs." +
                t1.calculateFee(2));

        System.out.println("Fee by minutes: Rs." +
                t2.calculateFee(90L));

        long entryTime = 1000000L;
        long exitTime = entryTime + 150L * 60000L;

        System.out.println("Fee by entry and exit time: Rs." +
                t4.calculateFee(entryTime, exitTime));

        System.out.println("Fee with discount: Rs." +
                t3.calculateFee("SAVE10", 180L));
    }
}
