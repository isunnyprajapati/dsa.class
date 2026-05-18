package recursion;

import java.util.*;

public class CountOfDigitsOfANumber {
    static int findCount(int n) {
        if (n >= 0 && n <= 9) {
            return 1;
        }
        // int sum = 0;
        // int y = n/10;
        // int sum = 1;
        return 1 + findCount(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(findCount(n));
        sc.close();
    }
}
