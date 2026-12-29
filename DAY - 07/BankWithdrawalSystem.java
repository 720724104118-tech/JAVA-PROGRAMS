import java.io.IOException;

// Parent Class
class WithdrawalBankAccount {

    int accountNumber;
    double balance;

    WithdrawalBankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) throws IOException {

        if (amount <= 0) {
            throw new IOException("Invalid withdrawal amount!");
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return balance;
        }

        balance = balance - amount;
        return balance;
    }
}

// Child Class 1: Savings Account
class WithdrawalSavingsAccount extends WithdrawalBankAccount {

    WithdrawalSavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return balance;
        }

        if (balance - amount < 5000) {
            System.out.println("Withdrawal rejected!");
            System.out.println("Minimum balance of Rs.5000 must be maintained.");
            return balance;
        }

        balance = balance - amount;
        return balance;
    }
}

// Child Class 2: Current Account
class WithdrawalCurrentAccount extends WithdrawalBankAccount {

    WithdrawalCurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return balance;
        }

        if (balance - amount < -50000) {
            System.out.println("Withdrawal rejected!");
            System.out.println("Overdraft limit of Rs.50000 exceeded.");
            return balance;
        }

        balance = balance - amount;
        return balance;
    }
}

// Child Class 3: Senior Citizen Account
class WithdrawalSeniorCitizenAccount extends WithdrawalBankAccount {

    WithdrawalSeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return balance;
        }

        if (amount > balance + 2000) {
            System.out.println("Withdrawal rejected!");
            System.out.println("Additional withdrawal benefit is Rs.2000.");
            return balance;
        }

        balance = balance - amount;
        return balance;
    }
}

// Main Class
public class BankWithdrawalSystem {

    public static void main(String[] args) throws IOException {

        WithdrawalBankAccount account;

        // Savings Account
        account = new WithdrawalSavingsAccount(101, 20000);

        System.out.println("SAVINGS ACCOUNT");
        System.out.println("Account Number: " + account.accountNumber);

        double remainingBalance = account.withdraw(10000);

        System.out.println("Remaining Balance: Rs." + remainingBalance);

        System.out.println("----------------------------");

        // Current Account
        account = new WithdrawalCurrentAccount(102, 20000);

        System.out.println("CURRENT ACCOUNT");
        System.out.println("Account Number: " + account.accountNumber);

        remainingBalance = account.withdraw(60000);

        System.out.println("Remaining Balance: Rs." + remainingBalance);

        System.out.println("----------------------------");

        // Senior Citizen Account
        account = new WithdrawalSeniorCitizenAccount(103, 20000);

        System.out.println("SENIOR CITIZEN ACCOUNT");
        System.out.println("Account Number: " + account.accountNumber);

        remainingBalance = account.withdraw(21000);

        System.out.println("Remaining Balance: Rs." + remainingBalance);

        System.out.println("----------------------------");
    }
}
