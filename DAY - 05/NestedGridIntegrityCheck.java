import java.util.Arrays;

class NestedGridIntegrityCheck {

    // Check structural and value equality
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    // Generate composite digest for the grid
    static int sheetDigest(Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Name", "Age", "Marks"},
            {"Alice", 20, 85.5},
            {"Bob", 21, 90.0},
            {"Details", new Object[]{"Pass", 100}}
        };

        // Different array instance with identical contents
        Object[][] sheet2 = {
            {"Name", "Age", "Marks"},
            {"Alice", 20, 85.5},
            {"Bob", 21, 90.0},
            {"Details", new Object[]{"Pass", 100}}
        };

        // Compare both sheets
        boolean equal = areSheetsEqual(sheet1, sheet2);

        System.out.println("Are both sheets equal? " + equal);

        // Generate digests
        int digest1 = sheetDigest(sheet1);
        int digest2 = sheetDigest(sheet2);

        System.out.println("Sheet 1 Digest: " + digest1);
        System.out.println("Sheet 2 Digest: " + digest2);

        // Verify digest equality
        System.out.println("Are digests equal? " + (digest1 == digest2));
    }
}
