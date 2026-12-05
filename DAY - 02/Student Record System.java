
class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    // Full constructor
    Student(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Four-argument constructor
    Student(int rollNo, String name,
            String course, double fees) {

        this(rollNo, name, course, fees,
             rollNo + "@student.com");
    }

    // Three-argument constructor
    Student(int rollNo, String name, String course) {

        this(rollNo, name, course, 50000.0);
    }

    // Two-argument constructor
    Student(int rollNo, String name) {

        this(rollNo, name, "General");
    }

    // Copy constructor
    Student(Student s) {

        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    void display() {

        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
        System.out.println("----------------");
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bala", "Java");
        Student s3 = new Student(103, "Charan",
                                 "Python", 40000);
        Student s4 = new Student(104, "David",
                                 "C++", 45000,
                                 "david@gmail.com");
        Student s5 = new Student(s4);

        System.out.println("Five Students:");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        // Change original
        s4.name = "Changed Name";

        System.out.println("After changing original:");

        System.out.println("Original: " + s4.name);
        System.out.println("Copy: " + s5.name);
    }
}
