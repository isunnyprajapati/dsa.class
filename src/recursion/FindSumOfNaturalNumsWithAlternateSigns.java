package recursion;

import java.util.*;

public class FindSumOfNaturalNumsWithAlternateSigns {

    static int findSum(int n) {
        if (n == 1)
            return 1;
        if (n % 2 == 0) {
            return (-n) + findSum(n - 1);
        } else {
            return n + findSum(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n;");
        int n = sc.nextInt();

        System.out.println(findSum(n));
        sc.close();
    }
}
