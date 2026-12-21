class Permissions {

    // Permission flags
    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    // Grant permission
    public static int grant(int current, int flag) {
        return current | flag;
    }

    // Revoke permission
    public static int revoke(int current, int flag) {
        return current & ~flag;
    }

    // Check permission
    public static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    // Toggle permission
    public static int toggle(int current, int flag) {
        return current ^ flag;
    }

    // Display permissions
    public static String describe(int current) {

        String result = "";

        if (has(current, ENTER)) {
            result = result + "ENTER|";
        }

        if (has(current, LOCK)) {
            result = result + "LOCK|";
        }

        if (has(current, GUEST)) {
            result = result + "GUEST|";
        }

        if (has(current, FREEZE)) {
            result = result + "FREEZE|";
        }

        if (result.isEmpty()) {
            return "NO PERMISSIONS";
        }

        return result.substring(0, result.length() - 1);
    }

    public static void main(String[] args) {

        int current = 0;

        System.out.println("Initial: " + describe(current));

        // Grant ENTER
        current = grant(current, ENTER);
        System.out.println("After granting ENTER: " + describe(current));

        // Grant GUEST
        current = grant(current, GUEST);
        System.out.println("After granting GUEST: " + describe(current));

        // Toggle LOCK
        current = toggle(current, LOCK);
        System.out.println("After toggling LOCK: " + describe(current));

        // Revoke ENTER
        current = revoke(current, ENTER);
        System.out.println("After revoking ENTER: " + describe(current));
    }
}
