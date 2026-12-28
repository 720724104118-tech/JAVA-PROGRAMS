class UniversityStudent {

    int studentId;
    String studentName;

    // Static variable
    static int totalStudents = 0;

    // Constructor
    UniversityStudent(int id, String name) {
        studentId = id;
        studentName = name;
        totalStudents++;
    }

    // Display student details
    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("----------------------");
    }

    // Static method
    static int getTotalStudents() {
        return totalStudents;
    }
}

public class UniversityRegistration {

    public static void main(String[] args) {

        // Creating four objects
        UniversityStudent s1 = new UniversityStudent(101, "Arun");
        UniversityStudent s2 = new UniversityStudent(102, "Priya");
        UniversityStudent s3 = new UniversityStudent(103, "Kumar");
        UniversityStudent s4 = new UniversityStudent(104, "Divya");

        System.out.println("UNIVERSITY STUDENT REGISTRATION");
        System.out.println("================================");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        // Accessing static method using class name
        System.out.println("Total Registered Students: "
                + UniversityStudent.getTotalStudents());
    }
}
