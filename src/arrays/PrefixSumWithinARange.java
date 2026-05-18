package arrays;

import java.util.*;

public class PrefixSumWithinARange {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter the length of array;");
            n = sc.nextInt();
            int[] arr = new int[n + 1];
            System.out.println("Enter the elements of array;");
            for (int i = 1; i <= n; i++) {
                arr[i] = sc.nextInt();
            }

            // for prefix sum;
            int[] pref = new int[n + 5];
            for (int i = 1; i <= n; i++) {
                arr[i] = arr[i - 1] + arr[i];
                pref[i] = arr[i];
            }

            // for specific range;
            System.out.println("enter the number of queries;");
            int q = sc.nextInt();
            while (q-- > 0) {
                int l, r;
                System.out.println("Enter the prefix range;");
                l = sc.nextInt();
                r = sc.nextInt();

                int sum = pref[r] - pref[l - 1];
                System.out.println("Sum is " + sum);
            }
        }
    }
}
