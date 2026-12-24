import java.util.Arrays;

class LazySlotPopulation {

    static void initWorkerIds(String[] workerIds, String prefix) {

        if (workerIds == null || prefix == null) {
            throw new IllegalArgumentException("Array and prefix cannot be null");
        }

        if (workerIds.length >= 10000) {

            // Parallel generation for large arrays
            Arrays.parallelSetAll(workerIds,
                i -> prefix + String.format("%03d", i));

        } else {

            // Normal generation for small arrays
            Arrays.setAll(workerIds,
                i -> prefix + String.format("%03d", i));
        }
    }

    public static void main(String[] args) {

        // Small worker pool
        String[] workerIds = new String[5];

        initWorkerIds(workerIds, "worker-");

        System.out.println("Worker IDs:");

        System.out.println(Arrays.toString(workerIds));

        // Large worker pool
        String[] largePool = new String[10000];

        initWorkerIds(largePool, "worker-");

        System.out.println("\nLarge Pool:");

        System.out.println("First ID: " + largePool[0]);

        System.out.println("Last ID: " + largePool[9999]);
    }
}
