class Calculator {

    // Two int values
    int add(int a, int b) {
        System.out.println("Two int overload");
        return a + b;
    }

    // Two double values
    double add(double a, double b) {
        System.out.println("Two double overload");
        return a + b;
    }

    // int and double
    double add(int a, double b) {
        System.out.println("int and double overload");
        return a + b;
    }

    // Three values
    int add(int a, int b, int c) {
        System.out.println("Three int overload");
        return a + b + c;
    }

    // Variable number of int values
    int add(int... numbers) {

        System.out.println("Varargs overload");

        int sum = 0;

        for (int n : numbers) {
            sum += n;
        }

        return sum;
    }

    // Circle area
    double area(double radius) {
        System.out.println("Circle area");
        return 3.14 * radius * radius;
    }

    // Rectangle area
    double area(double length, double width) {
        System.out.println("Rectangle area");
        return length * width;
    }

    // Triangle area
    double area(double base, double height,
                boolean triangle) {

        System.out.println("Triangle area");
        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(10, 20));
        System.out.println(c.add(10.5, 20.5));
        System.out.println(c.add(10, 20.5));
        System.out.println(c.add(10, 20, 30));
        System.out.println(c.add(1, 2, 3, 4, 5));

        // Tricky calls

        // int,double overload: long widens to double
        System.out.println(c.add(5, 10L));

        // int,int overload: char widens to int
        System.out.println(c.add('a', 1));

        // Varargs overload: zero arguments
        System.out.println(c.add());

        // Area methods
        System.out.println(c.area(5));
        System.out.println(c.area(10, 20));
        System.out.println(c.area(10, 20, true));
    }
}
