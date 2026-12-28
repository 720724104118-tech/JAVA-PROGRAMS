class StudentRecord {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    // 1. Five-argument constructor
    StudentRecord(int rollNo, String name, String course,
                  double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // 2. Four-argument constructor
    StudentRecord(int rollNo, String name,
                  String course, double fees) {

        this(rollNo, name, course, fees,
             rollNo + "@student.com");
    }

    // 3. Three-argument constructor
    StudentRecord(int rollNo, String name, String course) {

        this(rollNo, name, course, 50000.0);
    }

    // 4. Two-argument constructor
    StudentRecord(int rollNo, String name) {

        this(rollNo, name, "General");
    }

    // 5. Copy constructor
    StudentRecord(StudentRecord s) {

        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    // Display method
    void display() {

        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Course      : " + course);
        System.out.println("Fees        : " + fees);
        System.out.println("Email       : " + email);
        System.out.println("------------------------------");
    }
}

// Main class
public class StudentRecordSystem {

    public static void main(String[] args) {

        System.out.println("STUDENT RECORD SYSTEM");
        System.out.println("==============================");

        // Two-argument constructor
        StudentRecord s1 = new StudentRecord(101, "Arun");

        // Three-argument constructor
        StudentRecord s2 = new StudentRecord(102, "Bala", "Java");

        // Four-argument constructor
        StudentRecord s3 = new StudentRecord(
            103, "Charan", "Python", 40000.0
        );

        // Five-argument constructor
        StudentRecord s4 = new StudentRecord(
            104, "David", "C++", 45000.0, "david@gmail.com"
        );

        // Copy constructor
        StudentRecord s5 = new StudentRecord(s4);

        // Display all students
        System.out.println("\nFIVE STUDENT DETAILS\n");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        // Change original student
        s4.name = "Changed Name";
        s4.fees = 60000.0;

        System.out.println("\nAFTER CHANGING ORIGINAL STUDENT");

        System.out.println("\nOriginal Student:");
        s4.display();

        System.out.println("Copied Student:");
        s5.display();
    }
}
