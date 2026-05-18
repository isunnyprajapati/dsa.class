package arrays;

import java.util.*;

public class FindTheSecondLargestElement {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter the size of Array;");
            n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Enter the elements of array;");
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                }
            }
            for (int i = 0; i < n; i++) {
                if (arr[i] == max) {
                    arr[i] = Integer.MIN_VALUE;
                }
            }
            int max2 = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                if (arr[i] > max2) {
                    max2 = arr[i];
                }
            }
            System.out.println("Second largest element is " + max2);
        }
    }
}
