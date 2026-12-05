class GradeProcessor {

    static void process(int m1, int m2, int m3,
                        double w1, double w2, double w3) {

        double average = (m1 * w1 + m2 * w2 + m3 * w3)
                         / (w1 + w2 + w3);

        String grade = average >= 90 ? "A" :
                       average >= 75 ? "B" :
                       average >= 60 ? "C" : "F";

        boolean pass = average >= 40 &&
                       ((m1 >= 35 && m2 >= 35) ||
                        (m1 >= 35 && m3 >= 35) ||
                        (m2 >= 35 && m3 >= 35));

        System.out.println("Marks: " + m1 + ", " + m2 + ", " + m3);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Pass: " + pass);
        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        process(95, 92, 90, 1, 1, 1);
        process(80, 78, 75, 1, 1, 1);
        process(65, 62, 60, 1, 1, 1);
        process(80, 20, 10, 1, 1, 1);
    }
}
