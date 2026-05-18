package arrays;

import java.util.*;

public class RotatingAnArrayByKTimesWithoutHelpingArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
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

            // steps of rotations codes;
            for (int i = n - k, j = n - 1; i <= k / 2 && j >= k / 2; i++, j--) {
                int temp = 0;
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

            }
            for (int i = 0, j = (n - k - 1); i <= (n - k) / 2 && j >= (n - k) / 2; i++, j--) {
                int temp = 0;
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

            }
            // for(int i=0,j=(n-k); i<k && j<n; i++,j++){
            //
            // }

            for (int i = 0, j = n - 1; i <= n / 2 && j >= n / 2; i++, j--) {
                int temp = 0;
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

            }

            // printing array;
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
