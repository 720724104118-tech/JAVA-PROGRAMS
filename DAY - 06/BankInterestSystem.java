class SavingsBankAccount {

    // Instance variables
    int accountNumber;
    double balance;

    // Static variable - common interest rate
    static double annualInterestRate = 6.0;

    // Constructor
    SavingsBankAccount(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }

    // Display account details
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs. " + balance);
        System.out.println("Annual Interest Rate: "
                + annualInterestRate + "%");
        System.out.println("Interest: Rs. "
                + calculateInterest());
        System.out.println("---------------------------");
    }

    // Calculate interest for an account
    double calculateInterest() {
        return (balance * annualInterestRate) / 100;
    }

    // Static method to change common interest rate
    static void setInterestRate(double rate) {
        annualInterestRate = rate;
    }

    // Static method to calculate interest without creating an object
    static double calculateAccountInterest(double amount) {
        return (amount * annualInterestRate) / 100;
    }
}

public class BankInterestSystem {

    public static void main(String[] args) {

        // Creating three bank accounts
        SavingsBankAccount a1 =
                new SavingsBankAccount(1001, 50000);

        SavingsBankAccount a2 =
                new SavingsBankAccount(1002, 75000);

        SavingsBankAccount a3 =
                new SavingsBankAccount(1003, 100000);

        System.out.println("BANK ACCOUNT DETAILS");
        System.out.println("Initial Interest Rate: 6%");
        System.out.println("===========================");

        // Display accounts with initial interest rate
        a1.display();
        a2.display();
        a3.display();

        // Changing common interest rate
        System.out.println("Revising Interest Rate to 8%");
        SavingsBankAccount.setInterestRate(8.0);

        System.out.println("===========================");

        // Display accounts with revised interest rate
        a1.display();
        a2.display();
        a3.display();

        // Calculate interest using static method
        System.out.println("Interest without creating an object: Rs. "
                + SavingsBankAccount.calculateAccountInterest(60000));
    }
}
