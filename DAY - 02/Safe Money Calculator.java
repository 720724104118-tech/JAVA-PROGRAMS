
class Billing {

    static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");

        long whole = Long.parseLong(parts[0]);
        long decimal = Long.parseLong(parts[1]);

        return whole * 100 + decimal;
    }

    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {
        return "Rs. " + (paise / 100) + "."
                + String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        // Exact 0.1 + 0.2 calculation
        long a = toPaise("0.10");
        long b = toPaise("0.20");

        System.out.println("0.1 + 0.2 = " + format(a + b));

        // Three items
        long item1 = toPaise("100.00");
        long item2 = toPaise("200.00");
        long item3 = toPaise("300.00");

        long total = item1 + item2 + item3;

        long discounted = applyDiscount(total, 12);
        long finalAmount = addGst(discounted, 18);

        System.out.println("Original Amount: " + format(total));
        System.out.println("After Discount: " + format(discounted));
        System.out.println("Final Bill: " + format(finalAmount));
    }
}
