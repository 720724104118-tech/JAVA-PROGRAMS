class StaffMember {

    // Static variables
    static int nextEmployeeId = 1001;
    static int totalEmployees = 0;

    // Instance variables
    int employeeId;
    String employeeName;
    double salary;

    // Constructor
    StaffMember(String name, double sal) {

        employeeId = nextEmployeeId++;
        employeeName = name;
        salary = sal;

        totalEmployees++;
    }

    // Display employee details
    void display() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: Rs. " + salary);
        System.out.println("----------------------------");
    }

    // Static method
    static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }
}

public class StaffSalaryManager {

    public static void main(String[] args) {

        // Creating five employee objects
        StaffMember e1 = new StaffMember("Arun", 25000);
        StaffMember e2 = new StaffMember("Priya", 30000);
        StaffMember e3 = new StaffMember("Kumar", 35000);
        StaffMember e4 = new StaffMember("Divya", 40000);
        StaffMember e5 = new StaffMember("Rahul", 45000);

        System.out.println("EMPLOYEE PAYROLL MANAGEMENT");
        System.out.println("============================");

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        // Display total employee count
        StaffMember.displayTotalEmployees();
    }
}
