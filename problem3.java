import java.util.Scanner;

public class OddSeriesPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.print("Enter a number: ");
        int a = sc.nextInt();
        int n = (a % 2 == 0) ? a - 1 : a;

        System.out.print("Output: ");
        for (int i = 0; i < n; i++) {
            int oddNumber = 2 * i + 1;
            System.out.print(oddNumber);
            if (i != n - 1) {
                System.out.print(", ");
            }
        }


    }
}
