package _2Darrays;

import java.util.*;

public class FindSumInMatrixByCoordinatesMethod3 {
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

        for (int i = 0; i < r; i++) {
            for (int j = 1; j < c; j++) {
                arr[j][i] = arr[j][i] + arr[j - 1][i];
            }
        }

        int sum = 0;
        if (r1 > 0 || l1 > 0) {
            sum = (arr[l2][r2] - arr[l2][r1 - 1]) - (arr[l2][r2] - arr[l1 - 1][r2]);
        } else {
            sum = arr[l2][r2];
        }
        System.out.println("Sum is " + sum);
        sc.close();
    }
}
