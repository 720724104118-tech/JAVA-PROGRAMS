import java.util.Scanner;

public class Main {

    public static int sockMerchant(int n, int[] ar) {

        int pairs = 0;

        boolean[] used = new boolean[n];

        for (int i = 0; i < n; i++) {

            if (used[i]) {
                continue;
            }

            for (int j = i + 1; j < n; j++) {

                if (ar[i] == ar[j] && !used[j]) {

                    pairs++;
                    used[i] = true;
                    used[j] = true;
                    break;
                }
            }
        }

        return pairs;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] ar = new int[n];

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        int result = sockMerchant(n, ar);

        System.out.println(result);

        sc.close();
    }
}
