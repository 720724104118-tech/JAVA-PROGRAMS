class Shape {

    void draw() {
        System.out.println("Drawing Shape");
    }
}

class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing Circle");
    }
}

class Square extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing Square");
    }
}

class Renderer {

    // Overloaded methods
    void draw(Shape s) {
        System.out.println("Overload: Shape");
    }

    void draw(Circle c) {
        System.out.println("Overload: Circle");
    }

    void draw(Square s) {
        System.out.println("Overload: Square");
    }

    public static void main(String[] args) {

        Renderer r = new Renderer();

        Circle c = new Circle();
        Square s = new Square();

        Shape shape1 = c;
        Shape shape2 = s;

        System.out.println("Broken Version:");

        // Compile-time type is Shape
        r.draw(shape1);
        r.draw(shape2);

        System.out.println("\nFixed Version:");

        // Runtime overriding
        shape1.draw();
        shape2.draw();
    }
}
