import java.util.Arrays;

class QueueCapacityExpansion {

    static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                "New capacity cannot be smaller than current capacity"
            );
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] current = {
            new Event("Login"),
            new Event("Payment"),
            new Event("Logout")
        };

        System.out.println("Original Queue:");

        System.out.println(Arrays.toString(current));

        // Increase capacity from 3 to 6
        Event[] expanded = growQueue(current, 6);

        System.out.println("\nExpanded Queue:");

        System.out.println(Arrays.toString(expanded));

        System.out.println("\nNew Capacity: " + expanded.length);
    }
}

// Event class
class Event {

    String eventName;

    Event(String eventName) {
        this.eventName = eventName;
    }

    public String toString() {
        return eventName;
    }
}
