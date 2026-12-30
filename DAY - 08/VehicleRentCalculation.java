class RentVehicleBase
{
    final String registrationNumber;
    double rentalRate;

    static
    {
        System.out.println("1. RentVehicleBase Static Block");
    }

    RentVehicleBase(String registrationNumber, double rentalRate)
    {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    void calculateRentalAmount(int days)
    {
        System.out.println("General Rental Amount: " + (rentalRate * days));
    }

    void displayDetails()
    {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}

class RentCarType extends RentVehicleBase
{
    static
    {
        System.out.println("2. RentCarType Static Block");
    }

    RentCarType(String registrationNumber, double rentalRate)
    {
        super(registrationNumber, rentalRate);
    }

    @Override
    void calculateRentalAmount(int days)
    {
        double amount = rentalRate * days;
        double total = amount + (amount * 0.10);

        System.out.println("Car Rental Amount: " + total);
    }
}

class RentBikeType extends RentVehicleBase
{
    static
    {
        System.out.println("3. RentBikeType Static Block");
    }

    RentBikeType(String registrationNumber, double rentalRate)
    {
        super(registrationNumber, rentalRate);
    }

    @Override
    void calculateRentalAmount(int days)
    {
        double amount = rentalRate * days;
        double total = amount + (amount * 0.05);

        System.out.println("Bike Rental Amount: " + total);
    }
}

public class VehicleRentCalculation
{
    public static void main(String[] args)
    {
        RentVehicleBase car =
            new RentCarType("TN01AB1234", 2000);

        RentVehicleBase bike =
            new RentBikeType("TN02CD5678", 500);

        System.out.println("\n----- CAR DETAILS -----");
        car.displayDetails();
        car.calculateRentalAmount(3);

        System.out.println("\n----- BIKE DETAILS -----");
        bike.displayDetails();
        bike.calculateRentalAmount(3);
    }
}
