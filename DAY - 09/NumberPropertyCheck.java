import java.util.Scanner;

class NumberPropertyCheck {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        System.out.println("\n----- Number Property Analyzer -----");
        System.out.println("1. Check Positive or Negative");
        System.out.println("2. Check Even or Odd");
        System.out.println("3. Check Divisible by 5");
        System.out.println("4. Check Palindrome");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                if (number > 0) {
                    System.out.println(number + " is Positive.");
                } 
                else if (number < 0) {
                    System.out.println(number + " is Negative.");
                } 
                else {
                    System.out.println("The number is Zero.");
                }
                break;

            case 2:
                if (number % 2 == 0) {
                    System.out.println(number + " is Even.");
                } 
                else {
                    System.out.println(number + " is Odd.");
                }
                break;

            case 3:
                if (number % 5 == 0) {
                    System.out.println(number + " is Divisible by 5.");
                } 
                else {
                    System.out.println(number + " is Not divisible by 5.");
                }
                break;

            case 4:
                int original = number;
                int reverse = 0;

                while (number != 0) {

                    int digit = number % 10;

                    reverse = reverse * 10 + digit;

                    number = number / 10;
                }

                if (original == reverse) {
                    System.out.println(original + " is a Palindrome.");
                } 
                else {
                    System.out.println(original + " is Not a Palindrome.");
                }
                break;

            default:
                System.out.println("Invalid choice! Please select 1 to 4.");
        }

        sc.close();
    }
}
