
import java.util.Arrays;

class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    Booking(String guestName, int roomNumber,
            String[] services) {

        this.guestName = guestName;
        this.roomNumber = roomNumber;

        // Defensive copy
        this.services = services.clone();
    }

    // Copy constructor
    Booking(Booking b) {

        this(b.guestName, b.roomNumber, b.services);
    }

    // Getter returns a copy
    public String[] getServices() {
        return services.clone();
    }

    public void display() {

        System.out.println("Guest: " + guestName);
        System.out.println("Room: " + roomNumber);
        System.out.println("Services: " +
                           Arrays.toString(services));
    }

    public static void main(String[] args) {

        String[] originalServices = {
            "Spa", "Breakfast", "Swimming"
        };

        Booking b1 = new Booking("Arun", 101,
                                 originalServices);

        // Try changing original array
        originalServices[0] = "Changed";

        System.out.println("After changing original array:");
        b1.display();

        // Try changing getter result
        String[] received = b1.getServices();
        received[1] = "Changed Again";

        System.out.println("\nAfter changing getter array:");
        b1.display();

        // Copy constructor
        Booking b2 = new Booking(b1);

        System.out.println("\nCopied Booking:");
        b2.display();
    }
}
