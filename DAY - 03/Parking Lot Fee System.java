class Vehicle {

    String plate;
    String type;
    String ownerName;

    Vehicle(String plate) {
        this(plate, "Car");
    }

    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }

    Vehicle(String plate, String type,
            String ownerName) {

        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    // Copy constructor
    Vehicle(Vehicle v) {

        this(v.plate, v.type, v.ownerName);
    }
}

class ParkingTicket {

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    Vehicle vehicle;
    int extras;
    long durationMinutes;

    ParkingTicket(Vehicle vehicle,
                  int extras, long durationMinutes) {

        this.vehicle = vehicle;
        this.extras = extras;
        this.durationMinutes = durationMinutes;
    }

    // Rate selection using ternary operator
    long getRate() {

        return vehicle.type.equalsIgnoreCase("Bike") ? 10 :
               vehicle.type.equalsIgnoreCase("EV") ? 15 : 20;
    }

    // Calculate extra charges
    long getExtrasFee() {

        long fee = 0;

        if ((extras & VALET) != 0)
            fee += 30;

        if ((extras & COVERED) != 0)
            fee += 50;

        if ((extras & EV_CHARGING) != 0)
            fee += 40;

        return fee;
    }

    // Private common calculation
    private long calculate(long minutes) {

        if (minutes < 0) {
            throw new IllegalArgumentException(
                    "Duration cannot be negative");
        }

        // Round up to the next hour
        long hours = minutes / 60 +
                     (minutes % 60 == 0 ? 0 : 1);

        return hours * getRate() + getExtrasFee();
    }

    // By hours
    long calculateFee(int hours) {

        if (hours < 0) {
            throw new IllegalArgumentException("Invalid hours");
        }

        return calculate((long) hours * 60);
    }

    // By minutes
    long calculateFee(long minutes) {

        return calculate(minutes);
    }

    // By entry and exit time in milliseconds
    long calculateFee(long entryTime, long exitTime) {

        if (exitTime < entryTime) {
            throw new IllegalArgumentException("Invalid time");
        }

        long milliseconds = exitTime - entryTime;

        // Round up partial minutes
        long minutes = milliseconds / 60000 +
                (milliseconds % 60000 == 0 ? 0 : 1);

        return calculate(minutes);
    }

    // By discount code, using stored duration
    long calculateFee(String code) {

        long fee = calculate(durationMinutes);

        if ("PARK10".equalsIgnoreCase(code)) {
            fee = (fee * 90 + 50) / 100;
        }

        return fee;
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01", "Bike", "Arun");
        Vehicle v2 = new Vehicle("TN02", "Car", "Bala");
        Vehicle v3 = new Vehicle("TN03", "EV", "Charan");
        Vehicle v4 = new Vehicle("TN04", "Car", "David");
        Vehicle v5 = new Vehicle(v3);

        ParkingTicket t1 = new ParkingTicket(v1, 0, 60);
        ParkingTicket t2 = new ParkingTicket(v2, VALET, 120);
        ParkingTicket t3 = new ParkingTicket(
                v3, COVERED | EV_CHARGING, 180);
        ParkingTicket t4 = new ParkingTicket(
                v4, COVERED, 90);
        ParkingTicket t5 = new ParkingTicket(v5, 0, 240);

        System.out.println("Vehicle 1: Rs. " +
                t1.calculateFee(1));

        System.out.println("Vehicle 2: Rs. " +
                t2.calculateFee(120L));

        System.out.println("Vehicle 3: Rs. " +
                t3.calculateFee(180L));

        System.out.println("Vehicle 4: Rs. " +
                t4.calculateFee(0L, 5400000L));

        System.out.println("Vehicle 5: Rs. " +
                t5.calculateFee("PARK10"));
    }
}
