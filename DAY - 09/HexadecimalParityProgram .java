import java.util.Scanner;

class HexadecimalParityProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.nextLine();

        char last = Character.toUpperCase(
                hex.charAt(hex.length() - 1));

        if (last == '0' || last == '2' || last == '4'
                || last == '6' || last == '8'
                || last == 'A' || last == 'C'
                || last == 'E') {

            System.out.println("Even number");

        } else {

            System.out.println("Odd number");
        }

        sc.close();
    }
}
