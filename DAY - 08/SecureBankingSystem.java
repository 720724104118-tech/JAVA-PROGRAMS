class BankAccountSecure {

    // Fixed minimum balance (cannot be changed)
    static final double MINIMUM_BALANCE = 1000.0;

    // Account number cannot be changed
    private final long accountNumber;

    // Account balance
    protected double balance;

    // Constructor
    BankAccountSecure(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit money
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Common method for withdrawal
    void withdraw(double amount) {
        System.out.println("General withdrawal");
    }

    // Display account details
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

// Savings Account
class SavingsAccountSecure extends BankAccountSecure {

    SavingsAccountSecure(long accountNumber, double balance) {
        super(accountNumber, balance);
    }

    // Overriding withdrawal method
    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MINIMUM_BALANCE) {
            balance = balance - amount;
            System.out.println("Savings Account Withdrawal: " + amount);
        } else {
            System.out.println("Withdrawal denied! Minimum balance of "
                    + MINIMUM_BALANCE + " must be maintained.");
        }
    }
}

// Current Account
class CurrentAccountSecure extends BankAccountSecure {

    private double overdraftLimit = 5000.0;

    CurrentAccountSecure(long accountNumber, double balance) {
        super(accountNumber, balance);
    }

    // Overriding withdrawal method
    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= -overdraftLimit) {
            balance = balance - amount;
            System.out.println("Current Account Withdrawal: " + amount);
        } else {
            System.out.println("Withdrawal denied! Overdraft limit exceeded.");
        }
    }
}

// Main class
public class SecureBankingSystem {

    public static void main(String[] args) {

        // Creating Savings Account
        SavingsAccountSecure savings =
                new SavingsAccountSecure(10001, 10000);

        // Creating Current Account
        CurrentAccountSecure current =
                new CurrentAccountSecure(10002, 5000);

        System.out.println("===== SAVINGS ACCOUNT =====");

        savings.displayBalance();
        savings.deposit(2000);
        savings.withdraw(3000);
        savings.displayBalance();

        System.out.println();

        System.out.println("===== CURRENT ACCOUNT =====");

        current.displayBalance();
        current.deposit(1000);
        current.withdraw(8000);
        current.displayBalance();

        System.out.println();

        System.out.println("Minimum Balance: "
                + BankAccountSecure.MINIMUM_BALANCE);
    }
}
