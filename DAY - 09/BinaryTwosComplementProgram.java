import java.util.Scanner;

class BinaryTwosComplementProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a binary number: ");
        String binary = sc.nextLine();

        String ones = "";

        // Step 1: Find 1's complement

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '0') {
                ones += "1";
            } else {
                ones += "0";
            }
        }

        // Step 2: Add 1

        String twos = "";
        int carry = 1;

        for (int i = ones.length() - 1; i >= 0; i--) {

            int sum = (ones.charAt(i) - '0') + carry;

            twos = (sum % 2) + twos;

            carry = sum / 2;
        }

        System.out.println("1's Complement = " + ones);
        System.out.println("2's Complement = " + twos);

        // Step 3: Verify by adding original number

        int verificationCarry = 0;
        String verification = "";

        for (int i = binary.length() - 1; i >= 0; i--) {

            int sum = (binary.charAt(i) - '0')
                    + (twos.charAt(i) - '0')
                    + verificationCarry;

            verification = (sum % 2) + verification;

            verificationCarry = sum / 2;
        }

        System.out.println("Addition Result = " + verification);
        System.out.println("Final Carry = " + verificationCarry);

        sc.close();
    }
}
