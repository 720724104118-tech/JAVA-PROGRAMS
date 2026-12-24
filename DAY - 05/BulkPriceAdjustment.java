import java.util.Arrays;

class BulkPriceAdjustment {

    static double[] computeDailyBalances(double initialCapital, double[] factors) {

        // Validate initial capital
        if (!Double.isFinite(initialCapital)) {
            throw new IllegalArgumentException("Initial capital must be finite");
        }

        // Validate all percentage factors using stream
        boolean valid = Arrays.stream(factors)
                             .allMatch(Double::isFinite);

        if (!valid) {
            throw new IllegalArgumentException("Factors must be finite");
        }

        // Create a new array to avoid modifying the original factors
        double[] balances = factors.clone();

        // Calculate cumulative product
        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        // Multiply each cumulative product by initial capital
        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000.0;

        double[] factors = {1.01, 0.99, 1.02};

        double[] balances = computeDailyBalances(initialCapital, factors);

        System.out.println("Daily Balances:");

        Arrays.stream(balances)
              .forEach(value -> System.out.printf("%.2f%n", value));

    }
}
