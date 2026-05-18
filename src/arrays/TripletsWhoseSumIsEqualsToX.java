package arrays;

import java.util.*;

public class TripletsWhoseSumIsEqualsToX {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter Array length;");
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Array elements;");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter target sum;");
        int x = sc.nextInt();

        int[] pair = new int[n];
        int count = 0;
        System.out.print("Numbers pairs are : ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for (int l = j + 1; l < arr.length; l++) {
                    if (arr[i] + arr[j] + arr[l] == x) {
                        count++;
                        System.out.print(+arr[i] + "," + arr[j] + "," + arr[l] + "  ");
                    }
                }
            }
        }
        System.out.println();
        System.out.println("Pairs count is " + count);
        sc.close();
    }
}
