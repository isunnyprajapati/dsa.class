package recursion;

import java.util.*;

public class NthFibonacciNumber {
    static int findFibo(int n) {
        // Base case;
        if (n == 0 || n == 1) {
            return n;
        }
        // Sub-problems - recursive work;
        int nM1 = findFibo(n - 1);
        int nM2 = findFibo(n - 2);
        // Self-work;
        return nM1 + nM2;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter nth term of fibonacci series;");
            int n = sc.nextInt();
            System.out.println(findFibo(n));
        }
    }
}
