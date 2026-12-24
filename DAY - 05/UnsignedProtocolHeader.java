import java.util.Arrays;

class UnsignedProtocolHeader {

    // Compare two byte arrays as unsigned values
    static int compareUnsignedHeaders(byte[] left, byte[] right) {

        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] header1 = {(byte) 200};
        byte[] header2 = {(byte) 50};
        byte[] header3 = {(byte) 127};

        // Compare 200 with 50
        int result1 = compareUnsignedHeaders(header1, header2);

        // Compare 200 with 127
        int result2 = compareUnsignedHeaders(header1, header3);

        // Unit-style assertions
        assert result1 > 0 : "200 should be greater than 50";

        assert result2 > 0 : "200 should be greater than 127";

        System.out.println("Assertion 1 passed: 200 > 50");

        System.out.println("Assertion 2 passed: 200 > 127");

        System.out.println("All assertions passed!");

        // Display comparison results
        System.out.println("Comparison of 200 and 50: " + result1);

        System.out.println("Comparison of 200 and 127: " + result2);
    }
}
