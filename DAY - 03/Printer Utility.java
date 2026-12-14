class Printer {

    void print(int value) {
        System.out.println("int: " + value);
    }

    void print(long value) {
        System.out.println("long: " + value);
    }

    void print(double value) {
        System.out.println("double: " + value);
    }

    void print(char value) {
        System.out.println("char: " + value);
    }

    void print(String value) {
        System.out.println("String: " + value);
    }

    void print(int[] value) {
        System.out.println("int array: " +
                           java.util.Arrays.toString(value));
    }

    void print(Object value) {
        System.out.println("Object: " + value);
    }

    void print(String... values) {
        System.out.println("String varargs: " +
                           java.util.Arrays.toString(values));
    }

    public static void main(String[] args) {

        Printer p = new Printer();

        // Normal calls
        p.print(100);
        p.print(100L);
        p.print(10.5);
        p.print('A');
        p.print("Hello");

        // Arrays
        p.print(new int[]{10, 20, 30});

        // Widening
        short s = 10;
        byte b = 20;
        float f = 10.5f;

        p.print(s); // int overload
        p.print(b); // int overload
        p.print(f); // double overload

        // Boxing
        Integer i = 100;
        Character ch = 'B';

        p.print(i);  // Object overload
        p.print(ch); // Object overload

        // Null
        p.print((String) null);
        p.print((int[]) null);
        p.print((Object) null);

        // Varargs
        p.print("a", "b");

        // String array passed to varargs
        p.print(new String[]{"a", "b"});
    }
}
