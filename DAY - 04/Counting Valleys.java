import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String steps = sc.next();

        int level = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {

            char step = steps.charAt(i);

            if (step == 'U') {
                level++;
            } else {
                level--;
            }

            if (step == 'U' && level == 0) {
                valleys++;
            }
        }

        System.out.println(valleys);

        sc.close();
    }
}
