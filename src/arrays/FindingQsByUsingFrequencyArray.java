package arrays;

import java.util.*;
import static java.lang.Math.pow;

public class FindingQsByUsingFrequencyArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter the length of Array;");
            n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Enter the elements of array;");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int[] freq = new int[(int) pow(10, 5) + 5];
            int f = 0;
            for (int i = 0; i < n; i++) {
                f = arr[i];
                freq[f]++;
            }

            System.out.println("Enter number of queries;");
            int q = sc.nextInt();

            while (q > 0) {
                System.out.println("Enter number to be searched;");
                int x = sc.nextInt();
                if (freq[x] > 0) {
                    System.out.println("Yes! It is present;");
                } else {
                    System.out.println("No! It is not present;");
                }
                q--;
            }
        }
    }
}
