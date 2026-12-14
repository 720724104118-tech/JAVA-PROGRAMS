class Account {

    long accountNumber;
    double balance;

    Account(long accountNumber, double balance) {

        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Full transfer method
    void transfer(double amount, Account to,
                  String remark, boolean notifyBySms) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if (balance < amount) {
            System.out.println("Insufficient Balance");
            return;
        }

        this.balance -= amount;
        to.balance += amount;

        System.out.println("Transaction Successful");
        System.out.println("From: " + accountNumber);
        System.out.println("To: " + to.accountNumber);
        System.out.println("Amount: " + amount);
        System.out.println("Remark: " + remark);
        System.out.println("SMS: " + notifyBySms);
        System.out.println("--------------------");
    }

    // Two arguments
    void transfer(double amount, Account to) {

        transfer(amount, to, "Normal Transfer", false);
    }

    // Three arguments
    void transfer(double amount, Account to,
                  String remark) {

        transfer(amount, to, remark, false);
    }

    // Boolean argument
    void transfer(double amount, Account to,
                  boolean notifyBySms) {

        transfer(amount, to, "Bank Transfer", notifyBySms);
    }

    // Reversed parameter order
    void transfer(Account to, double amount) {

        transfer(amount, to, "Reversed Signature", false);
    }

    public static void main(String[] args) {

        Account acc1 = new Account(1001, 10000);
        Account acc2 = new Account(1002, 5000);

        // First overload
        acc1.transfer(100, acc2);

        // Second overload
        acc1.transfer(200, acc2, "Fees Payment");

        // Third overload
        acc1.transfer(300, acc2, true);

        // Fourth overload
        acc1.transfer(acc2, 400);

        System.out.println("Account 1 Balance: " +
                           acc1.balance);

        System.out.println("Account 2 Balance: " +
                           acc2.balance);
    }
}
