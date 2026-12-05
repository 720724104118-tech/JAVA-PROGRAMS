class Vehicle {

    Vehicle(String name) {
        System.out.println("Vehicle Constructor");
    }

    void describe() {
        System.out.println("Vehicle Description");
    }
}

class Car extends Vehicle {

    int wheels = 4;

    Car() {
        super("Generic");
        System.out.println("Car Constructor");
    }

    @Override
    void describe() {
        System.out.println("Car wheels: " + wheels);
    }

    public static void main(String[] args) {

        Car c = new Car();

        // Call after complete initialization
        c.describe();
    }
}
