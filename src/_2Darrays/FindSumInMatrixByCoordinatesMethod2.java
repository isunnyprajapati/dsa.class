package _2Darrays;

import java.util.*;

public class FindSumInMatrixByCoordinatesMethod2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r, c;
        System.out.println("Enter rows and columns of matrix;");
        r = sc.nextInt();
        c = sc.nextInt();
        int[][] arr = new int[r][c];
        System.out.println("Enter " + r * c + " elements of matrix;");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the coordinates for sum;");
        int l1 = sc.nextInt();
        int r1 = sc.nextInt();
        int l2 = sc.nextInt();
        int r2 = sc.nextInt();

        for (int i = 0; i < r; i++) {
            for (int j = 1; j < c; j++) {
                arr[i][j] = arr[i][j] + arr[i][j - 1];
            }
        }

        int sum = 0;
        for (int i = l1; i <= l2; i++) {
            // r1 to r2 range sum;
            if (r1 >= 1) {
                sum = arr[i][r2] - arr[i][r1 - 1];
            } else {
                sum += arr[i][r2];
            }
        }
        System.out.println("Sum is " + sum);
        sc.close();
    }
}
