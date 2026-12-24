import java.util.Arrays;

class BoundedInsertionPointLookup {

    static int findOrInsertionSlot(long[] timestamps,
                                   int fromIndex,
                                   int toIndex,
                                   long targetKey) {

        int result = Arrays.binarySearch(
            timestamps, fromIndex, toIndex, targetKey
        );

        // If the element is found, return its index
        if (result >= 0) {
            return result;
        }

        // If not found, calculate the insertion point
        return -result - 1;
    }

    public static void main(String[] args) {

        long[] timestamps = {100, 200, 300, 400, 500, 600, 700};

        int fromIndex = 1;
        int toIndex = 6;

        // Test 1: Existing timestamp
        long target1 = 400;

        int result1 = findOrInsertionSlot(
            timestamps, fromIndex, toIndex, target1
        );

        System.out.println("Existing key index: " + result1);

        // Test 2: Non-existing timestamp
        long target2 = 350;

        int result2 = findOrInsertionSlot(
            timestamps, fromIndex, toIndex, target2
        );

        System.out.println("Insertion position: " + result2);

        // Test 3: Target greater than all elements in range
        long target3 = 650;

        int result3 = findOrInsertionSlot(
            timestamps, fromIndex, toIndex, target3
        );

        System.out.println("Insertion position: " + result3);
    }
}
