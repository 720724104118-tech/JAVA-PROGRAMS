
class Permissions {

    static int ENTER = 1;
    static int LOCK = 2;
    static int GUEST = 4;
    static int FREEZE = 8;

    // Grant permission
    static int grant(int current, int flag) {
        return current | flag;
    }

    // Revoke permission
    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    // Check permission
    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    // Toggle permission
    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    // Display permissions
    static String describe(int current) {

        String result = "";

        if (has(current, ENTER))
            result += "ENTER";

        if (has(current, LOCK)) {
            if (!result.equals(""))
                result += "|";
            result += "LOCK";
        }

        if (has(current, GUEST)) {
            if (!result.equals(""))
                result += "|";
            result += "GUEST";
        }

        if (has(current, FREEZE)) {
            if (!result.equals(""))
                result += "|";
            result += "FREEZE";
        }

        return result.equals("") ? "NONE" : result;
    }
}

public class Main {

    public static void main(String[] args) {

        int current = 0;

        current = Permissions.grant(current, Permissions.ENTER);
        current = Permissions.grant(current, Permissions.GUEST);
        System.out.println(Permissions.describe(current));

        current = Permissions.toggle(current, Permissions.LOCK);
        System.out.println(Permissions.describe(current));

        current = Permissions.revoke(current, Permissions.ENTER);
        System.out.println(Permissions.describe(current));
    }
}
