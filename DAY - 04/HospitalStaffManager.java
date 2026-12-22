import java.util.ArrayList;

class HospitalStaff {
    int id;
    String name;
    double salary;

    // Constructor
    HospitalStaff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Base salary calculation
    double calculateSalary() {
        return salary;
    }

    // Display payroll details
    void displayPayroll() {
        System.out.println("Staff ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: Rs. " + salary);
        System.out.println("Total Salary: Rs. " + calculateSalary());
    }
}

class HospitalDoctor extends HospitalStaff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    HospitalDoctor(int id, String name, double salary,
                   String specialization, double consultationFee,
                   int patientsSeen) {

        super(id, name, salary);

        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    @Override
    double calculateSalary() {
        return salary + (consultationFee * patientsSeen);
    }

    @Override
    void displayPayroll() {
        System.out.println("\n--- DOCTOR PAYROLL ---");
        super.displayPayroll();
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: Rs. " + consultationFee);
        System.out.println("Patients Seen: " + patientsSeen);
    }
}

class HospitalNurse extends HospitalStaff {
    String shift;
    int wardNumber;

    double nightAllowance = 3000;

    HospitalNurse(int id, String name, double salary,
                  String shift, int wardNumber) {

        super(id, name, salary);

        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    @Override
    double calculateSalary() {

        if (shift.equalsIgnoreCase("Night")) {
            return salary + nightAllowance;
        }

        return salary;
    }

    @Override
    void displayPayroll() {
        System.out.println("\n--- NURSE PAYROLL ---");
        super.displayPayroll();
        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
    }
}

class HospitalTechnician extends HospitalStaff {
    String labName;
    int certifications;

    double bonusPerCertification = 1000;

    HospitalTechnician(int id, String name, double salary,
                       String labName, int certifications) {

        super(id, name, salary);

        this.labName = labName;
        this.certifications = certifications;
    }

    @Override
    double calculateSalary() {
        return salary + (certifications * bonusPerCertification);
    }

    @Override
    void displayPayroll() {
        System.out.println("\n--- TECHNICIAN PAYROLL ---");
        super.displayPayroll();
        System.out.println("Lab Name: " + labName);
        System.out.println("Certifications: " + certifications);
    }
}

public class HospitalStaffManager {

    public static void main(String[] args) {

        // Create one collection for all staff members
        ArrayList<HospitalStaff> staffList = new ArrayList<>();

        staffList.add(new HospitalDoctor(
            101, "Arun", 50000,
            "Cardiology", 500, 20
        ));

        staffList.add(new HospitalNurse(
            102, "Priya", 25000,
            "Night", 5
        ));

        staffList.add(new HospitalTechnician(
            103, "Karthik", 30000,
            "Blood Testing Lab", 3
        ));

        staffList.add(new HospitalNurse(
            104, "Divya", 25000,
            "Day", 3
        ));

        // Print payroll report
        System.out.println("===== HOSPITAL PAYROLL REPORT =====");

        double totalPayroll = 0;

        for (HospitalStaff staff : staffList) {

            staff.displayPayroll();

            totalPayroll += staff.calculateSalary();

            System.out.println("------------------------------");
        }

        System.out.println("\n===== TOTAL PAYROLL =====");
        System.out.println("Total Hospital Salary: Rs. " + totalPayroll);
    }
}
