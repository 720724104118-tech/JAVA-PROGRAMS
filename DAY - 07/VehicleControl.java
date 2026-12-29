class BaseVehicleControl {

    protected void startEngine() {
        System.out.println("Vehicle engine started");
    }

    protected double calculateMileage() {
        return 0.0;
    }

    public void displayVehicleDetails() {
        System.out.println("General Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing completed");
    }
}

// Petrol Car
class PetrolCarControl extends BaseVehicleControl {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine ignition started");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Petrol Car");
        System.out.println("Mileage: " + calculateMileage() + " km/litre");
    }
}

// Electric Car
class ElectricCarControl extends BaseVehicleControl {

    @Override
    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 6.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Electric Car");
        System.out.println("Mileage: " + calculateMileage() + " km/kWh");
    }
}

// Hybrid Car
class HybridCarControl extends BaseVehicleControl {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine and electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Hybrid Car");
        System.out.println("Mileage: " + calculateMileage() + " km/litre (combined)");
    }
}

// Main Class
public class VehicleControl {

    public static void main(String[] args) {

        BaseVehicleControl v;

        System.out.println("----- PETROL CAR -----");

        v = new PetrolCarControl();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        System.out.println("----- ELECTRIC CAR -----");

        v = new ElectricCarControl();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        System.out.println("----- HYBRID CAR -----");

        v = new HybridCarControl();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();
        v.serviceVehicle();
    }
}
