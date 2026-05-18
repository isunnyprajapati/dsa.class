package arrays;

import java.util.*;

public class CheckShortingInArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter the number of elements;");
            n = sc.nextInt();
            int[] arr = new int[n];

            System.out.println("Enter the elements of arrays;");
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            // For test of shorting;
            boolean shorted = true;
            for (int i = 1; i < arr.length; i++) {
                if (arr[i] < arr[i - 1]) {
                    shorted = false;
                    break;
                }
            }
            if (shorted)
                System.out.println("Array is shorted;");
            else
                System.out.println("Array is not shorted;");
        }
    }
}
