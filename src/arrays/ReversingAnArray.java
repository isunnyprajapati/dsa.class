package arrays;

import java.util.*;

public class ReversingAnArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter the size of array;");
            n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Enter the elements of array;");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            // With the help of a new Array;
            // int[] arr2 = new int[n];
            // for(int i=0, j=(n-1); i<n && j>=0; i++,j--){
            // arr2[i] = arr[j];
            // }
            // for(int i=0; i<n; i++){
            // arr[i] = arr2[i];
            // }
            // System.out.print("Elements after reverse : ");
            // for(int i=0; i<n; i++){
            // System.out.print(arr[i]+" ");
            // }
            // Without new array;
            for (int i = 0, j = n - 1; i <= n / 2 && j >= n / 2; i++, j--) {
                int temp = 0;
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

            }
            for (int j = 0; j < n; j++) {
                System.out.print(arr[j] + " ");
            }
        }
    }
}
