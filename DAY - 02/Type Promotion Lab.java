
class TypePromotion {

    static void show(Object o) {
        System.out.println(o.getClass().getSimpleName());
    }

    public static void main(String[] args) {

        // 1. byte + byte
        byte a = 10;
        byte b = 20;

        Object result1 = a + b;

        System.out.println("byte + byte = " + result1);
        System.out.print("Type: ");
        show(result1);

        // 2. char + int
        char ch = 'A';
        int num = 10;

        Object result2 = ch + num;

        System.out.println("\nchar + int = " + result2);
        System.out.print("Type: ");
        show(result2);

        // 3. Compound assignment
        int x = 10;
        x *= 2.5;

        System.out.println("\nCompound Assignment: " + x);

        // 4. Integer division
        int p = 10;
        int q = 3;

        System.out.println("\nInteger Division: " + (p / q));
        System.out.println("Floating Division: " +
                ((double) p / q));

        // 5. int to float precision
        int large = 16777217;
        float f = large;

        System.out.println("\nOriginal int: " + large);
        System.out.println("Converted float: " + f);
    }
}
