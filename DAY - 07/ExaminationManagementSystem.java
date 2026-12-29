class UniversityExamination {

    String studentName;

    UniversityExamination(String studentName) {
        this.studentName = studentName;
    }

    // Instance method
    double calculateResult() {
        return 0;
    }

    // Static method
    static void showExaminationType() {
        System.out.println("General Examination");
    }

    // Method overloading
    void displayMarks(int marks) {
        System.out.println("Marks: " + marks);
    }

    void displayMarks(double marks) {
        System.out.println("Marks: " + marks);
    }
}

class UniversityTheoryExamination extends UniversityExamination {

    double writtenMarks;
    double internalMarks;

    UniversityTheoryExamination(String name, double written, double internal) {
        super(name);
        writtenMarks = written;
        internalMarks = internal;
    }

    @Override
    double calculateResult() {
        return (writtenMarks * 0.80) + (internalMarks * 0.20);
    }

    // Static method hiding
    static void showExaminationType() {
        System.out.println("Theory Examination");
    }
}

class UniversityPracticalExamination extends UniversityExamination {

    double practicalMarks;
    double vivaMarks;

    UniversityPracticalExamination(String name, double practical, double viva) {
        super(name);
        practicalMarks = practical;
        vivaMarks = viva;
    }

    @Override
    double calculateResult() {
        return (practicalMarks * 0.60) + (vivaMarks * 0.40);
    }

    static void showExaminationType() {
        System.out.println("Practical Examination");
    }
}

class UniversityProjectExamination extends UniversityExamination {

    double projectMarks;
    double presentationMarks;

    UniversityProjectExamination(String name, double project, double presentation) {
        super(name);
        projectMarks = project;
        presentationMarks = presentation;
    }

    @Override
    double calculateResult() {
        return (projectMarks * 0.70) + (presentationMarks * 0.30);
    }

    static void showExaminationType() {
        System.out.println("Project Examination");
    }
}

public class ExaminationManagementSystem {

    public static void main(String[] args) {

        UniversityExamination[] exams = new UniversityExamination[3];

        exams[0] = new UniversityTheoryExamination("Arun", 80, 90);
        exams[1] = new UniversityPracticalExamination("Bala", 90, 80);
        exams[2] = new UniversityProjectExamination("Chitra", 85, 90);

        System.out.println("EXAMINATION RESULTS");
        System.out.println("===================");

        for (int i = 0; i < exams.length; i++) {

            System.out.println("\nStudent Name: " + exams[i].studentName);

            System.out.println("Final Result: " + exams[i].calculateResult());
        }

        // Correct way to call static methods
        System.out.println("\nSTATIC METHOD HIDING");
        UniversityExamination.showExaminationType();
        UniversityTheoryExamination.showExaminationType();
        UniversityPracticalExamination.showExaminationType();
        UniversityProjectExamination.showExaminationType();

        // Method overloading
        System.out.println("\nMETHOD OVERLOADING");

        exams[0].displayMarks(85);
        exams[0].displayMarks(85.5);
    }
}
