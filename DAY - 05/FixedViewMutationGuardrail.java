import java.util.Arrays;
import java.util.List;

class FixedViewMutationGuardrail {

    // Reset all roster elements to the default role
    static void resetShiftRoster(String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);
    }

    // Return a fixed-size list backed by the original array
    static List<String> getRosterView(String[] roster) {

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {"Manager", "Developer", "Tester", "Designer"};

        System.out.println("Original Roster:");
        System.out.println(Arrays.toString(roster));

        // Reset all positions
        resetShiftRoster(roster, "OPEN");

        System.out.println("\nAfter Reset:");
        System.out.println(Arrays.toString(roster));

        // Create fixed-size list
        List<String> rosterList = getRosterView(roster);

        // Modify an element using the list
        rosterList.set(1, "Developer");

        System.out.println("\nAfter Modifying List:");
        System.out.println("List: " + rosterList);
        System.out.println("Array: " + Arrays.toString(roster));

        // Test add operation
        try {
            rosterList.add("Manager");
        } catch (UnsupportedOperationException e) {
            System.out.println("\nAdd operation is not allowed!");
        }
    }
}
