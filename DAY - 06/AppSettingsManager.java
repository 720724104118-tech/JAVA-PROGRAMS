class ApplicationSettings {

    // Static variables
    static String applicationName;
    static String version;
    static int maxUserSessions;

    // Static block
    static {
        applicationName = "University Portal";
        version = "2.5";
        maxUserSessions = 100;

        System.out.println("Application Configuration Initialized");
    }

    // Method to display configuration details
    static void displaySettings() {

        System.out.println("Application Name: " + applicationName);
        System.out.println("Version: " + version);
        System.out.println("Maximum User Sessions: " + maxUserSessions);
        System.out.println("-----------------------------");
    }

    // Static method to check version
    static boolean checkVersion(String requiredVersion) {

        return version.equals(requiredVersion);
    }
}

public class AppSettingsManager {

    public static void main(String[] args) {

        // Display application configuration
        System.out.println("APPLICATION CONFIGURATION");
        System.out.println("============================");

        ApplicationSettings.displaySettings();

        // Display configuration again
        System.out.println("Displaying Settings Again:");
        ApplicationSettings.displaySettings();

        // Check version without creating an object
        String check = "2.5";

        if (ApplicationSettings.checkVersion(check)) {
            System.out.println("Version " + check + " is supported.");
        } else {
            System.out.println("Version " + check + " is not supported.");
        }
    }
}
