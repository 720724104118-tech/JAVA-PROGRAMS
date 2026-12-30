abstract class OnlinePayment
{
    private final String transactionId;
    protected double amount;

    OnlinePayment(String transactionId, double amount)
    {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    // Common transaction validation
    void validateTransaction()
    {
        if (amount > 0)
        {
            System.out.println("Transaction Validation: Successful");
            System.out.println("Transaction ID: " + transactionId);
            System.out.println("Payment Amount: Rs. " + amount);
        }
        else
        {
            System.out.println("Transaction Validation: Failed");
        }
    }

    // Different payment methods implement this differently
    abstract void processPayment();
}

// Credit Card Payment
class GatewayCreditCard extends OnlinePayment
{
    GatewayCreditCard(String transactionId, double amount)
    {
        super(transactionId, amount);
    }

    @Override
    void processPayment()
    {
        System.out.println("Processing Credit Card Payment...");
        validateTransaction();

        if (amount > 0)
        {
            System.out.println("Verifying Credit Card Details");
            System.out.println("Credit Card Payment Successful");
        }
    }
}

// UPI Payment
class GatewayUPI extends OnlinePayment
{
    GatewayUPI(String transactionId, double amount)
    {
        super(transactionId, amount);
    }

    @Override
    void processPayment()
    {
        System.out.println("Processing UPI Payment...");
        validateTransaction();

        if (amount > 0)
        {
            System.out.println("Verifying UPI ID");
            System.out.println("UPI Payment Successful");
        }
    }
}

// Net Banking Payment
class GatewayNetBanking extends OnlinePayment
{
    GatewayNetBanking(String transactionId, double amount)
    {
        super(transactionId, amount);
    }

    @Override
    void processPayment()
    {
        System.out.println("Processing Net Banking Payment...");
        validateTransaction();

        if (amount > 0)
        {
            System.out.println("Connecting to Bank Server");
            System.out.println("Net Banking Payment Successful");
        }
    }
}

// Main Class
public class ECommercePaymentManager
{
    public static void main(String[] args)
    {
        OnlinePayment payment1 =
            new GatewayCreditCard("TXN101", 2500);

        OnlinePayment payment2 =
            new GatewayUPI("TXN102", 1500);

        OnlinePayment payment3 =
            new GatewayNetBanking("TXN103", 3500);

        System.out.println("===== CREDIT CARD PAYMENT =====");
        payment1.processPayment();

        System.out.println();

        System.out.println("===== UPI PAYMENT =====");
        payment2.processPayment();

        System.out.println();

        System.out.println("===== NET BANKING PAYMENT =====");
        payment3.processPayment();
    }
}
