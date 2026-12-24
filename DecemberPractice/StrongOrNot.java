package DecemberPractice;

import java.util.Scanner;

class StrongOrNot {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = 0;
        int n1 = n;
        int sum = 0;
        while (n > 0) {
            x = n % 10;
            System.out.println("x:" + x);
            int val = fact(x);
            sum += val;
            System.out.println(val);
            n = n / 10;
        }
        if (sum == n1) {
            System.out.println("It is strong number");
        }

        else {
            System.out.println("It is not a strong number");
        }
    }

    public static int fact(int x) {
        int f = x;
        for (int i = x - 1; i > 0; i--) {
            f = f * i;
        }
        return f;
    }
}
