package loops;

import java.util.*;

public class FibonacciSeriesOfNTerms {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            int a = 0;
            int b = 1;
            System.out.print("Enter a number for Fibonacci series : ");
            n = sc.nextInt();
            System.out.print("Fibonacci series is : ");
            for (int i = 1; i <= n; i++) {
                if (i == 1) {
                    System.out.print(a + "  ");
                    continue;
                }
                if (i == 2) {
                    System.out.print(b + "  ");
                    continue;
                }
                int fib = a + b;
                System.out.print(fib + "  ");
                a = b;
                b = fib;
            }
        }
    }
}
