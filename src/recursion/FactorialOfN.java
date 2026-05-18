package recursion;

import java.util.*;

public class FactorialOfN {
    static int findFactorial(int n) {
        if (n == 1) {
            return 1;
        }
        // int nM1 = findFactorial(n-1);
        // int fact = n*findFactorial(n-1);
        return n * findFactorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n;");
        int n = sc.nextInt();

        System.out.println(findFactorial(n));
        sc.close();
    }
}
