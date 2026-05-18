package arrays;

import java.util.*;

public class RotatingAnArrayByKTimes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int k;
        System.out.println("Enter the length of array;");
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of array;");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the number of rotations;");
        k = sc.nextInt();
        if (k >= n) {
            k = k % n;
        }
        int[] arr2 = new int[n];

        // steps of rotations codes;
        for (int i = k, j = 0; i < (n) && j < n; i++, j++) {
            arr2[i] = arr[j];
        }
        for (int i = 0, j = (n - k); i < k && j < n; i++, j++) {
            arr2[i] = arr[j];
        }

        // printing array;
        for (int i = 0; i < n; i++) {
            System.out.print(arr2[i] + " ");
        }
        sc.close();
    }
}
