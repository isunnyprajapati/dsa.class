package arrays;

import java.util.*;

public class PairsWhoseSumIsEqualsToX {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter Array length;");
            n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Array elements;");
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println("Enter x;");
            int x = sc.nextInt();

            int count = 0;
            System.out.print("Numbers pair is : ");
            for (int i = 0; i < arr.length; i++) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] + arr[j] == x) {
                        count++;
                        System.out.print(+arr[i] + "," + arr[j] + " ");
                    }
                }
            }
            System.out.println();
            System.out.println("Pairs count is " + count);
        }
    }
}
