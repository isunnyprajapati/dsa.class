package loops;

import java.util.*;

public class GCD {
    static int findGCD(int x, int y) {
        while (x % y != 0) {
            int rem = x % y;
            x = y;
            y = rem;
        }
        return y;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number;");
        int x = sc.nextInt();
        System.out.println("Enter second number;");
        int y = sc.nextInt();

        System.out.println(findGCD(x, y));
        sc.close();
    }
}
