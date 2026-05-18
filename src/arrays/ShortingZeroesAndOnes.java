package arrays;

import java.util.*;

public class ShortingZeroesAndOnes {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter the length of array");
            n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Enter the elements of array;");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int zeroes = 0;
            for (int i = 0; i < n; i++) {
                if (arr[i] == 0) {
                    zeroes++;
                }
            }
            for (int i = 0, j = zeroes; i < zeroes && j < n; i++, j++) {
                arr[i] = 0;
                arr[j] = 1;
            }
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
