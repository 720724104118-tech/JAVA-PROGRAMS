import java.util.Arrays;

class LogWindowSlice {

    static double[] extractWindow(double[] samples, int start, int end) {

        if (start < 0 || start > end) {
            throw new IllegalArgumentException("Invalid start or end index");
        }

        return Arrays.copyOfRange(samples, start, end);
    }

    public static void main(String[] args) {

        double[] samples = {10.5, 20.5, 30.5, 40.5, 50.5};

        double[] result = extractWindow(samples, 2, 8);

        System.out.println("Extracted Window: " + Arrays.toString(result));
    }
}
