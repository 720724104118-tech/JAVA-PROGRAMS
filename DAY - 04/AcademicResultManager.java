class Person {
    String name;
    int age;

    // Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Display Person details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;
    String department;

    // Constructor
    Student(String name, int age, int rollNumber, String department) {
        super(name, age);

        this.rollNumber = rollNumber;
        this.department = department;
    }

    // Display Student details
    @Override
    void display() {
        super.display();

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    // Constructor
    GraduateStudent(String name, int age, int rollNumber,
                    String department, double cgpa, String thesisTitle) {

        super(name, age, rollNumber, department);

        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    // Calculate academic result
    String calculateResult() {
        if (cgpa >= 8.5) {
            return "Distinction";
        } else if (cgpa >= 7.0) {
            return "First Class";
        } else {
            return "Pass";
        }
    }

    // Display GraduateStudent details
    @Override
    void display() {
        super.display();

        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + calculateResult());
    }
}

public class AcademicResultManager {

    public static void main(String[] args) {

        GraduateStudent student1 = new GraduateStudent(
            "Arun", 23, 101, "Computer Science",
            9.2, "Artificial Intelligence"
        );

        GraduateStudent student2 = new GraduateStudent(
            "Priya", 24, 102, "Information Technology",
            7.8, "Cloud Computing"
        );

        GraduateStudent student3 = new GraduateStudent(
            "Karthik", 22, 103, "Electronics",
            6.5, "Embedded Systems"
        );

        System.out.println("===== STUDENT 1 DETAILS =====");
        student1.display();

        System.out.println("\n===== STUDENT 2 DETAILS =====");
        student2.display();

        System.out.println("\n===== STUDENT 3 DETAILS =====");
        student3.display();
    }
}
