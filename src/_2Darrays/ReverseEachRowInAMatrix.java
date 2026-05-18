package _2Darrays;

import java.util.*;

public class ReverseEachRowInAMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and columns of matrix;");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int[][] arr = new int[r1][c1];

        // input of 1st Matrix; //(input of 2D array)
        System.out.println("Enter the elements of matrix;");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        // for reverse of each row;
        for (int i = 0; i < r1; i++) {
            for (int j = 0, k = c1 - 1; j <= c1 / 2 && k >= c1 / 2; j++, k--) {
                int temp = 0;
                temp = arr[i][j];
                arr[i][j] = arr[i][k];
                arr[i][k] = temp;
            }
        }
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
