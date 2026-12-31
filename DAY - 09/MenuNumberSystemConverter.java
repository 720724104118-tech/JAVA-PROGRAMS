import java.util.Scanner;

class MenuNumberSystemConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
        } else {

            System.out.println("\nChoose a conversion:");
            System.out.println("1. Binary");
            System.out.println("2. Octal");
            System.out.println("3. Hexadecimal");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Binary: " + convert(number, 2));
                    break;

                case 2:
                    System.out.println("Octal: " + convert(number, 8));
                    break;

                case 3:
                    System.out.println("Hexadecimal: " + convert(number, 16));
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }

    static String convert(int number, int base) {

        char[] digits = "0123456789ABCDEF".toCharArray();

        String result = "";

        if (number == 0) {
            return "0";
        }

        while (number > 0) {

            int remainder = number % base;

            result = digits[remainder] + result;

            number = number / base;
        }

        return result;
    }
}
