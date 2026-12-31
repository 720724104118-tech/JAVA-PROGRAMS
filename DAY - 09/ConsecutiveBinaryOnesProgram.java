import java.util.Scanner;

class ConsecutiveBinaryOnesProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int number = sc.nextInt();

        String binary = Integer.toBinaryString(number);

        int count = 0;
        int maxCount = 0;

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '1') {

                count++;

                if (count > maxCount) {
                    maxCount = count;
                }

            } else {

                count = 0;
            }
        }

        System.out.println("Binary number = " + binary);
        System.out.println("Maximum consecutive 1s = " + maxCount);

        sc.close();
    }
}
