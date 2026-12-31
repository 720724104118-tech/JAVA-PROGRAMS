import java.util.Scanner;

class BinaryOnesParityProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int number = sc.nextInt();

        String binary = Integer.toBinaryString(number);

        int count = 0;

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '1') {
                count++;
            }
        }

        System.out.println("Binary number = " + binary);
        System.out.println("Number of 1s = " + count);

        if (count % 2 == 0) {
            System.out.println("Even number of 1s");
        } else {
            System.out.println("Odd number of 1s");
        }

        sc.close();
    }
}
