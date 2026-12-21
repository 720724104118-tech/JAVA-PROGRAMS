public class BitTricks {

    // a) Swap two numbers using XOR
    public static void swap(int a, int b) {

        System.out.println("Before swapping: a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swapping:  a = " + a + ", b = " + b);
    }

    // b) Check whether a number is a power of 2
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // c) Count the number of set bits
    public static int countSetBits(int n) {

        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }

    // d) Check whether a number is odd
    public static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    // e) Multiply by 8 using left shift
    public static int multiplyBy8(int n) {
        return n << 3;
    }

    // e) Divide by 4 using right shift
    public static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        // Test a: Swap
        System.out.println("A) SWAP USING XOR");
        swap(10, 20);

        // Test values
        int[] numbers = {8, 10, 16, 7, 32, -5};

        System.out.println("\nB) POWER OF TWO");
        for (int n : numbers) {
            System.out.println(n + " : " + isPowerOfTwo(n));
        }

        System.out.println("\nC) COUNT SET BITS");
        for (int n : numbers) {
            System.out.println(n + " : " + countSetBits(n));
        }

        System.out.println("\nD) CHECK ODD");
        for (int n : numbers) {
            System.out.println(n + " : " + isOdd(n));
        }

        System.out.println("\nE) MULTIPLY BY 8 AND DIVIDE BY 4");
        for (int n : numbers) {
            System.out.println("Number: " + n);
            System.out.println("Multiply by 8: " + multiplyBy8(n));
            System.out.println("Divide by 4: " + divideBy4(n));
        }

        // Difference between >> and >>>
        int negative = -16;

        System.out.println("\nF) RIGHT SHIFT DIFFERENCE");
        System.out.println("Original number: " + negative);
        System.out.println("Using >>  : " + (negative >> 2));
        System.out.println("Using >>> : " + (negative >>> 2));
    }
}
