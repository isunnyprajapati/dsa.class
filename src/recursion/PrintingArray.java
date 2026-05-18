package recursion;

import java.util.*;

public class PrintingArray {
    static void printArray(int[] arr, int idx) {
        if (idx == arr.length)
            return;
        System.out.print(arr[idx] + " ");
        printArray(arr, ++idx);
    }

    static void printArray2(int[] arr, int n) {
        if (n == -1)
            return;
        printArray2(arr, n - 1);
        System.out.print(arr[n] + " ");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        }
        // System.out.println("Enter ");
        int[] arr = { 2, 4, 3, 5, 6 };
        int n = arr.length - 1;

        printArray(arr, 0); // idx = initial index;
        printArray2(arr, n); // n = total number of elements;
    }
}
