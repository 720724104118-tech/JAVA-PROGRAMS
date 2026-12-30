class UniversityEmployee {

    final int employeeId;
    final String employeeName;
    double basicSalary;

    // Parent class constructor
    UniversityEmployee(int id, String name, double salary) {

        employeeId = id;
        employeeName = name;
        basicSalary = salary;
    }

    // Common method
    void displayDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
    }

    double calculateSalary() {

        return basicSalary;
    }
}


// Teaching Staff
class UniversityTeacher extends UniversityEmployee {

    UniversityTeacher(int id, String name, double salary) {

        super(id, name, salary);
    }

    @Override
    double calculateSalary() {

        return basicSalary + (basicSalary * 0.20);
    }
}


// Administrative Staff
class UniversityAdministrator extends UniversityEmployee {

    UniversityAdministrator(int id, String name, double salary) {

        super(id, name, salary);
    }

    @Override
    double calculateSalary() {

        return basicSalary + (basicSalary * 0.10);
    }
}


// Main class
public class UniversityEmployeeManager {

    public static void main(String[] args) {

        UniversityTeacher teacher =
            new UniversityTeacher(101, "Arun", 40000);

        UniversityAdministrator administrator =
            new UniversityAdministrator(102, "Priya", 30000);


        System.out.println("----- TEACHING STAFF -----");

        teacher.displayDetails();

        System.out.println("Total Salary: " +
            teacher.calculateSalary());


        System.out.println("\n----- ADMINISTRATIVE STAFF -----");

        administrator.displayDetails();

        System.out.println("Total Salary: " +
            administrator.calculateSalary());
    }
}
