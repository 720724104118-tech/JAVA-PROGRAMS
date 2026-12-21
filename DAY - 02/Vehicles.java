class Vehicles {

    Vehicles(String name) {
        System.out.println("Vehicles Constructor");
    }

    void describe() {
        System.out.println("Vehicles Description");
    }
}

class Car extends Vehicles {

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
