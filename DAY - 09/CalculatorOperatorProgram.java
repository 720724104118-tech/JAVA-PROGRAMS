import java.util.Scanner;

class CalculatorOperatorProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter an operator (+, -, *, /, %): ");
        char operator = sc.next().charAt(0);

        switch (operator) {

            case '+':
                System.out.println("Addition = " + (num1 + num2));
                break;

            case '-':
                System.out.println("Subtraction = " + (num1 - num2));
                break;

            case '*':
                System.out.println("Multiplication = " + (num1 * num2));
                break;

            case '/':
                if (num2 != 0) {
                    System.out.println("Division = " + (num1 / num2));
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;

            case '%':
                if (num2 != 0) {
                    System.out.println("Remainder = " + (num1 % num2));
                } else {
                    System.out.println("Error: Modulus by zero is not allowed.");
                }
                break;

            default:
                System.out.println("Invalid operator!");
        }

        sc.close();
    }
}
