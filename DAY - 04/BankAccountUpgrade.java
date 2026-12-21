class BankAccount {

    long accountNumber;
    String holderName;
    double balance;

    // Constructor
    BankAccount(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Copy constructor
    BankAccount(BankAccount account) {
        this.accountNumber = account.accountNumber;
        this.holderName = account.holderName;
        this.balance = account.balance;
    }

    // Deposit amount
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: Rs." + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Withdraw amount
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful: Rs." + amount);
        } else {
            System.out.println("Withdrawal failed");
        }
    }

    // Display account details
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: Rs." + balance);
    }
}

class SavingsAccount extends BankAccount {

    double interestRate;
    double minimumBalance;

    // Constructor
    SavingsAccount(BankAccount account, double interestRate,
                   double minimumBalance) {

        super(account);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Override withdraw method
    @Override
    void withdraw(double amount) {

        if (amount > 0 && balance - amount >= minimumBalance) {

            balance -= amount;

            System.out.println("Withdrawal successful: Rs." + amount);
        } else {

            System.out.println("Withdrawal rejected!");
            System.out.println("Minimum balance of Rs."
                    + minimumBalance + " must be maintained.");
        }
    }

    // Credit interest
    void creditInterest() {

        double interest = balance * interestRate / 100;

        balance += interest;

        System.out.println("Interest credited: Rs." + interest);
    }

    // Display savings account details
    void displaySavingsAccount() {

        System.out.println("\n----- SAVINGS ACCOUNT DETAILS -----");

        display();

        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: Rs." + minimumBalance);
    }
}

public class BankAccountUpgrade {

    public static void main(String[] args) {

        // Existing bank account
        BankAccount account = new BankAccount(
                123456789L, "Arun", 10000
        );

        System.out.println("----- EXISTING ACCOUNT -----");
        account.display();

        // Create savings account using copy constructor
        SavingsAccount savings = new SavingsAccount(
                account, 5, 2000
        );

        // Display savings account
        savings.displaySavingsAccount();

        // Successful withdrawal
        System.out.println("\n----- SUCCESSFUL WITHDRAWAL -----");
        savings.withdraw(3000);

        savings.display();

        // Rejected withdrawal
        System.out.println("\n----- REJECTED WITHDRAWAL -----");
        savings.withdraw(6000);

        savings.display();

        // Credit interest
        System.out.println("\n----- CREDIT INTEREST -----");
        savings.creditInterest();

        savings.displaySavingsAccount();
    }
}
