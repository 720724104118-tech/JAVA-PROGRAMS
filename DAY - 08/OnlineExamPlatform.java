abstract class ExamQuestion {

    private String questionText;
    private final int maximumMarks;

    // Constructor
    ExamQuestion(String questionText, int maximumMarks) {
        this.questionText = questionText;
        this.maximumMarks = maximumMarks;
    }

    // Common display method
    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maximumMarks);
    }

    // Abstract method
    abstract void evaluateAnswer(String answer);
}

// Multiple Choice Question
class MCQQuestion extends ExamQuestion {

    private String correctAnswer;

    MCQQuestion(String questionText, int maximumMarks,
                 String correctAnswer) {

        super(questionText, maximumMarks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    void evaluateAnswer(String answer) {

        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct Answer!");
            System.out.println("Marks Awarded: " + getMarks());
        } else {
            System.out.println("Wrong Answer!");
            System.out.println("Marks Awarded: 0");
        }
    }

    int getMarks() {
        return 1;
    }
}

// Descriptive Question
class DescriptiveQuestion extends ExamQuestion {

    DescriptiveQuestion(String questionText, int maximumMarks) {
        super(questionText, maximumMarks);
    }

    @Override
    void evaluateAnswer(String answer) {

        System.out.println("Descriptive Answer Submitted.");
        System.out.println("Answer: " + answer);
        System.out.println("Answer requires manual evaluation.");
    }
}

// Main class
public class OnlineExamPlatform {

    public static void main(String[] args) {

        System.out.println("===== ONLINE EXAMINATION PLATFORM =====");

        // Creating MCQ question
        MCQQuestion mcq = new MCQQuestion(
            "Which language is used for Android development?",
            1,
            "Java"
        );

        System.out.println("\n----- MULTIPLE CHOICE QUESTION -----");

        mcq.displayQuestion();
        mcq.evaluateAnswer("Java");

        // Creating descriptive question
        DescriptiveQuestion descriptive = new DescriptiveQuestion(
            "Explain the concept of inheritance in Java.",
            10
        );

        System.out.println("\n----- DESCRIPTIVE QUESTION -----");

        descriptive.displayQuestion();
        descriptive.evaluateAnswer(
            "Inheritance allows one class to acquire the properties and methods of another class."
        );
    }
}
