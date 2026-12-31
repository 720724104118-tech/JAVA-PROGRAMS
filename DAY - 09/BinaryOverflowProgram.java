import java.util.Scanner;

class BinaryOverflowProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();

        System.out.print("Enter fixed bit size: ");
        int bits = sc.nextInt();

        while (a.length() < bits) {
            a = "0" + a;
        }

        while (b.length() < bits) {
            b = "0" + b;
        }

        int carry = 0;
        String result = "";

        for (int i = bits - 1; i >= 0; i--) {

            int sum = (a.charAt(i) - '0')
                    + (b.charAt(i) - '0') + carry;

            result = (sum % 2) + result;

            carry = sum / 2;
        }

        System.out.println("Result = " + result);

        if (carry == 1) {
            System.out.println("Overflow occurred");
        } else {
            System.out.println("No overflow");
        }

        sc.close();
    }
}
