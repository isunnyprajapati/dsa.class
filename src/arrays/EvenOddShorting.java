package arrays;

import java.util.*;

public class EvenOddShorting {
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

            // for swapping;
            for (int i = 0, j = n - 1; i <= n / 2 && j >= n / 2;) {
                if (arr[i] % 2 == 0) {
                    i++;
                }
                if (arr[j] % 2 != 0) {
                    j--;
                }

                if (arr[i] % 2 != 0 && arr[j] % 2 == 0) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                    i++;
                    j--;
                }

            }
            // printing array;
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
