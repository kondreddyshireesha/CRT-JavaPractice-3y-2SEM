
import java.util.*;

public class SumOfDigits {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // System.out.println(solve(n));
        System.out.println(solve(n));
        sc.close();
    }

    public static int solve(int n) {
        int sum = 0;

        while (n > 0) {
            sum = sum + (n % 10);
            n = n / 10;

        }
        // System.out.println(x);
        return sum;
    }
}
