import java.util.ArrayList;

abstract class BaseShape {
    String name;

    BaseShape(String name) {
        this.name = name;
    }

    abstract double area();
}

class CircleShape extends BaseShape {
    double radius;

    CircleShape(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class RectangleShape extends BaseShape {
    double length;
    double breadth;

    RectangleShape(double length, double breadth) {
        super("Rectangle");
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double area() {
        return length * breadth;
    }
}

class TriangleShape extends BaseShape {
    double base;
    double height;

    TriangleShape(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeAreaManager {

    public static void main(String[] args) {

        ArrayList<BaseShape> shapes = new ArrayList<>();

        shapes.add(new CircleShape(5));
        shapes.add(new RectangleShape(10, 6));
        shapes.add(new TriangleShape(8, 5));

        double largestArea = 0;
        BaseShape largestShape = null;

        System.out.println("===== SHAPE AREA DETAILS =====");

        for (BaseShape s : shapes) {

            double currentArea = s.area();

            System.out.printf("%s Area: %.2f%n",
                    s.name, currentArea);

            if (currentArea > largestArea) {
                largestArea = currentArea;
                largestShape = s;
            }
        }

        System.out.println("\n===== LARGEST AREA =====");

        System.out.println("Shape: " + largestShape.name);

        System.out.printf("Largest Area: %.2f%n", largestArea);
    }
}
