package arrays;

import java.util.*;

// Note only works on non-decreasing arrays;

public class SquaredElementsShortedInNonDecreasingOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter the length of array;");
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of array;");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] ans = new int[n];
        // for swapping;
        for (int i = 0, j = n - 1, k = n - 1; i <= n / 2 && j >= n / 2 && k >= 0;) {

            if (arr[i] * arr[i] > arr[j] * arr[j]) {
                ans[k] = arr[i] * arr[i];
                k--;
                i++;
            } else {
                ans[k] = arr[j] * arr[j];
                j--;
                k--;
            }

        }
        // printing array;
        for (int i = 0; i < n; i++) {
            System.out.print(ans[i] + " ");
        }
        sc.close();
    }
}
