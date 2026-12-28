class SecureUser {

    // Static variables
    static int maxAttempts;
    
    // Instance variables
    String username;
    int loginAttempts;
    boolean isLocked;

    // Static block
    static {
        maxAttempts = 3;
        System.out.println("Login Security Policy Loaded");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println("--------------------------------");
    }

    // Constructor
    SecureUser(String name) {
        username = name;
        loginAttempts = 0;
        isLocked = false;
    }

    // Login method
    void login(String password) {

        System.out.println("Login attempt for: " + username);

        if (isLocked) {
            System.out.println("Account is LOCKED!");
            System.out.println("----------------------------");
            return;
        }

        if (password.equals("java123")) {
            System.out.println("Login Successful!");
            loginAttempts = 0;
        } else {
            loginAttempts++;

            System.out.println("Incorrect Password!");
            System.out.println("Attempts Used: " + loginAttempts);

            if (loginAttempts >= maxAttempts) {
                isLocked = true;
                System.out.println("Account Locked!");
            }
        }

        System.out.println("----------------------------");
    }

    // Static method to check login eligibility
    static boolean canLogin(SecureUser user) {
        return !user.isLocked && user.loginAttempts < maxAttempts;
    }

    // Display user details
    void display() {
        System.out.println("Username: " + username);
        System.out.println("Login Attempts: " + loginAttempts);
        System.out.println("Account Locked: " + isLocked);
        System.out.println("----------------------------");
    }
}

public class LoginSecurityManager {

    public static void main(String[] args) {

        // Creating three user objects
        SecureUser u1 = new SecureUser("Arun");
        SecureUser u2 = new SecureUser("Priya");
        SecureUser u3 = new SecureUser("Kumar");

        System.out.println("\nLOGIN SECURITY MANAGEMENT");
        System.out.println("============================");

        // User 1: Successful login
        u1.login("java123");

        // User 2: Incorrect password twice, then successful login
        u2.login("wrong123");
        u2.login("wrong456");
        u2.login("java123");

        // User 3: Three incorrect attempts
        u3.login("wrong111");
        u3.login("wrong222");
        u3.login("wrong333");

        // Display all user details
        System.out.println("\nFINAL USER DETAILS");
        System.out.println("============================");

        u1.display();
        u2.display();
        u3.display();

        // Check login eligibility using static method
        System.out.println("LOGIN ELIGIBILITY");
        System.out.println("============================");

        System.out.println("Arun can login: " + SecureUser.canLogin(u1));
        System.out.println("Priya can login: " + SecureUser.canLogin(u2));
        System.out.println("Kumar can login: " + SecureUser.canLogin(u3));
    }
}
