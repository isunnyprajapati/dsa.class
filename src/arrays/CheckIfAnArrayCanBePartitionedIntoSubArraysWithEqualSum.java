package arrays;

import java.util.*;

public class CheckIfAnArrayCanBePartitionedIntoSubArraysWithEqualSum {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter the length of array;");
            n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Enter the elements of array;");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            // 5 3 2 6 3 1
            // for prefix sum;
            int[] pref = new int[n];
            pref[0] = arr[0];
            for (int i = 1; i < n; i++) {
                pref[i] = pref[i - 1] + arr[i];
            }
            System.out.print("Prefix : ");
            for (int i = 0; i < n; i++) {
                System.out.print(pref[i] + " ");
            }
            System.out.println();

            // for suffix;
            int[] suf = new int[n];
            suf[n - 1] = arr[n - 1];
            for (int i = n - 2; i >= 0; i--) {
                suf[i] = arr[i] + suf[i + 1];
            }
            System.out.print("Suffix : ");
            for (int i = 0; i < n; i++) {
                System.out.print(suf[i] + " ");
            }
            System.out.println();

            // for sub-array check;
            boolean couldbe = true;
            for (int i = 0; i < n - 1; i++) {
                if (pref[i] == suf[i + 1]) {
                    System.out.println("It could be divided into sub-arrays;");
                    couldbe = true;
                    break;
                } else {
                    couldbe = false;
                }
            }
            if (!couldbe) {
                System.out.println("It could not be divided into sub-arrays;");
            }
        }
    }
}
