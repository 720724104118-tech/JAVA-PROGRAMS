class Institution {
    String name;
    String location;

    // Constructor
    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution object is created.");
    }

    void display() {
        System.out.println("Institution Name: " + name);
        System.out.println("Location: " + location);
    }

    // Cleanup method
    void cleanup() {
        System.out.println("Institution object is cleaned up.");
    }
}

class College extends Institution {
    String affiliatedUniversity;
    int numberOfDepartments;

    // Constructor
    College(String name, String location,
            String affiliatedUniversity, int numberOfDepartments) {

        super(name, location);

        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;

        System.out.println("College object is created.");
    }

    @Override
    void display() {
        super.display();

        System.out.println("Affiliated University: " + affiliatedUniversity);
        System.out.println("Number of Departments: " + numberOfDepartments);
    }

    // Cleanup method
    @Override
    void cleanup() {
        System.out.println("College object is cleaned up.");
        super.cleanup();
    }
}

class Department extends College {
    String deptName;
    String hod;

    // Constructor
    Department(String name, String location,
               String affiliatedUniversity, int numberOfDepartments,
               String deptName, String hod) {

        super(name, location, affiliatedUniversity, numberOfDepartments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department object is created.");
    }

    @Override
    void display() {
        super.display();

        System.out.println("Department Name: " + deptName);
        System.out.println("HOD: " + hod);
    }

    // Cleanup method
    @Override
    void cleanup() {
        System.out.println("Department object is cleaned up.");
        super.cleanup();
    }
}

public class UniversityHierarchyManager {

    public static void main(String[] args) {

        System.out.println("===== CREATING DEPARTMENT =====");

        Department dept = new Department(
            "Hindusthan College of Engineering and Technology",
            "Coimbatore",
            "Anna University",
            8,
            "Computer Science",
            "Dr. Kumar"
        );

        System.out.println("\n===== DEPARTMENT DETAILS =====");

        dept.display();

        System.out.println("\n===== CLEANUP PROCESS =====");

        dept.cleanup();

        dept = null;

        System.out.println("\nDepartment reference is now null.");
    }
}
