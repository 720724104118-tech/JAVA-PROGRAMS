import java.util.Arrays;

class FirstDivergentPacketByte {

    static int firstDiffIndex(byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40, 50};

        byte[] replica = {10, 20, 35, 40, 50};

        int result = firstDiffIndex(primary, replica);

        if (result == -1) {
            System.out.println("Both arrays are identical.");
        } else {
            System.out.println("First difference found at index: " + result);
        }

        // Testing identical arrays
        byte[] a = {1, 2, 3};
        byte[] b = {1, 2, 3};

        System.out.println("Identical arrays: " + firstDiffIndex(a, b));

        // Testing prefix arrays
        byte[] c = {1, 2, 3};
        byte[] d = {1, 2, 3, 4, 5};

        System.out.println("Prefix arrays: " + firstDiffIndex(c, d));
    }
}
