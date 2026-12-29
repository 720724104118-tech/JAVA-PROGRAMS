class SalaryEmployee {

    int employeeId;
    String employeeName;
    double basicSalary;

    SalaryEmployee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    protected double calculateSalary() {
        return basicSalary;
    }
}

// Permanent Employee
class SalaryPermanentEmployee extends SalaryEmployee {

    SalaryPermanentEmployee(int id, String name, double basicSalary) {
        super(id, name, basicSalary);
    }

    @Override
    protected double calculateSalary() {

        double hra = basicSalary * 20 / 100;
        double da = basicSalary * 10 / 100;

        return basicSalary + hra + da;
    }
}

// Contract Employee
class SalaryContractEmployee extends SalaryEmployee {

    int workingDays;
    double dailyWage;

    SalaryContractEmployee(int id, String name, int workingDays, double dailyWage) {
        super(id, name, 0);

        this.workingDays = workingDays;
        this.dailyWage = dailyWage;
    }

    @Override
    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}

// Intern
class SalaryIntern extends SalaryEmployee {

    SalaryIntern(int id, String name) {
        super(id, name, 0);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

// Main Class
public class EmployeeSalarySystem {

    public static void main(String[] args) {

        SalaryEmployee emp;

        // Permanent Employee
        emp = new SalaryPermanentEmployee(101, "Arun", 30000);

        System.out.println("PERMANENT EMPLOYEE");
        System.out.println("Employee ID: " + emp.employeeId);
        System.out.println("Employee Name: " + emp.employeeName);
        System.out.println("Salary: Rs." + emp.calculateSalary());

        System.out.println("------------------------------");

        // Contract Employee
        emp = new SalaryContractEmployee(102, "Bala", 20, 800);

        System.out.println("CONTRACT EMPLOYEE");
        System.out.println("Employee ID: " + emp.employeeId);
        System.out.println("Employee Name: " + emp.employeeName);
        System.out.println("Salary: Rs." + emp.calculateSalary());

        System.out.println("------------------------------");

        // Intern
        emp = new SalaryIntern(103, "Chitra");

        System.out.println("INTERN");
        System.out.println("Employee ID: " + emp.employeeId);
        System.out.println("Employee Name: " + emp.employeeName);
        System.out.println("Salary: Rs." + emp.calculateSalary());

        System.out.println("------------------------------");
    }
}
