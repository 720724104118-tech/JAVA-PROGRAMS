abstract class AttendanceEmployee {

    private int employeeId;
    private String employeeName;

    // Attendance policy code cannot be changed
    final String policyCode;

    int totalWorkingDays;
    int presentDays;

    double dailySalary;

    // Constructor
    AttendanceEmployee(int employeeId, String employeeName,
                       String policyCode, int totalWorkingDays,
                       int presentDays, double dailySalary) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.policyCode = policyCode;
        this.totalWorkingDays = totalWorkingDays;
        this.presentDays = presentDays;
        this.dailySalary = dailySalary;
    }

    // Common attendance recording method
    void recordAttendance() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Attendance Policy Code: " + policyCode);
        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Present Days: " + presentDays);

        int absentDays = totalWorkingDays - presentDays;
        System.out.println("Absent Days: " + absentDays);
    }

    // Abstract method for salary deduction
    abstract double calculateDeduction();

    // Common attendance report
    void generateReport() {
        System.out.println("\n----- ATTENDANCE REPORT -----");
        recordAttendance();
        System.out.println("Daily Salary: Rs." + dailySalary);
        System.out.println("Salary Deduction: Rs." + calculateDeduction());
        System.out.println("Final Salary: Rs."
                + (presentDays * dailySalary - calculateDeduction()));
    }
}

// Permanent Employee
class PermanentAttendanceEmployee extends AttendanceEmployee {

    PermanentAttendanceEmployee(int employeeId, String employeeName,
                                String policyCode, int totalWorkingDays,
                                int presentDays, double dailySalary) {

        super(employeeId, employeeName, policyCode,
              totalWorkingDays, presentDays, dailySalary);
    }

    // Permanent employees have a 50% deduction
    // of daily salary for each absent day
    @Override
    double calculateDeduction() {
        int absentDays = totalWorkingDays - presentDays;
        return absentDays * dailySalary * 0.50;
    }
}

// Contract Employee
class ContractAttendanceEmployee extends AttendanceEmployee {

    ContractAttendanceEmployee(int employeeId, String employeeName,
                               String policyCode, int totalWorkingDays,
                               int presentDays, double dailySalary) {

        super(employeeId, employeeName, policyCode,
              totalWorkingDays, presentDays, dailySalary);
    }

    // Contract employees have a full daily salary deduction
    // for each absent day
    @Override
    double calculateDeduction() {
        int absentDays = totalWorkingDays - presentDays;
        return absentDays * dailySalary;
    }
}

// Main class
public class AttendanceManagementSystem {

    public static void main(String[] args) {

        // Creating permanent employee
        PermanentAttendanceEmployee permanent =
            new PermanentAttendanceEmployee(
                101, "Arun", "ATT-P101", 30, 26, 1000);

        // Creating contract employee
        ContractAttendanceEmployee contract =
            new ContractAttendanceEmployee(
                102, "Rahul", "ATT-C102", 30, 25, 800);

        System.out.println("===== PERMANENT EMPLOYEE =====");
        permanent.generateReport();

        System.out.println("\n===== CONTRACT EMPLOYEE =====");
        contract.generateReport();
    }
}
