
class BitTricks {

    public static void main(String[] args) {

        // a) Swap using XOR
        int a = 10;
        int b = 20;

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swap: " + a + " " + b);

        // b) Power of Two
        System.out.println("8 is power of 2: " +
                ((8 > 0) && ((8 & (8 - 1)) == 0)));

        // c) Count Set Bits
        int n = 15;
        int count = 0;

        while (n != 0) {
            count += n & 1;
            n = n >>> 1;
        }

        System.out.println("Set Bits: " + count);

        // d) Odd or Even
        int num = 7;

        System.out.println("Is Odd: " + ((num & 1) != 0));

        // e) Multiply by 8 and Divide by 4
        int x = 16;

        System.out.println("Multiply by 8: " + (x << 3));
        System.out.println("Divide by 4: " + (x >> 2));

        // Difference between >> and >>>
        int negative = -8;

        System.out.println("Right Shift: " + (negative >> 1));
        System.out.println("Unsigned Shift: " + (negative >>> 1));

        // Additional test values
        int[] values = {2, 4, 8, 16, 32};

        for (int value : values) {
            System.out.println(value + " -> " +
                    ((value > 0) &&
                    ((value & (value - 1)) == 0)));
        }
    }
}
