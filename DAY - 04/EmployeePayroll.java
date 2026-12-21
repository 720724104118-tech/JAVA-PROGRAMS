class Employee {

    int id;
    String name;
    double basicSalary;

    // Default constructor
    Employee() {
        id = 0;
        name = "Not Assigned";
        basicSalary = 0.0;
    }

    // Parameterized constructor
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    // Update employee details later
    void setDetails(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    // Display employee details
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: Rs." + basicSalary);
    }
}

class Manager extends Employee {

    double bonusPercentage;
    int teamSize;

    // Default constructor
    Manager() {
        super();
        bonusPercentage = 0.0;
        teamSize = 0;
    }

    // Parameterized constructor
    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {

        super(id, name, basicSalary);

        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    // Calculate total salary
    double calculateSalary() {
        double bonus = basicSalary * bonusPercentage / 100;
        return basicSalary + bonus;
    }

    // Display manager details
    void displayManager() {

        System.out.println("\n----- MANAGER DETAILS -----");

        display();

        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: Rs." + calculateSalary());
    }
}

public class EmployeePayroll {

    public static void main(String[] args) {

        // Test 1: Manager with full details
        Manager m1 = new Manager(
            101, "Arun", 50000, 10, 5
        );

        m1.displayManager();

        // Test 2: Manager registered without details
        Manager m2 = new Manager();

        m2.displayManager();

        // Fill details later
        System.out.println("\n----- UPDATING MANAGER DETAILS -----");

        m2.setDetails(102, "Kumar", 40000);
        m2.bonusPercentage = 15;
        m2.teamSize = 8;

        m2.displayManager();
    }
}
