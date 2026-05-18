package _2Darrays;

import java.util.*;

public class AddingTwoMatrices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and columns of 1st matrix;");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int[][] arr = new int[r1][c1];

        // input of 1st Matrix; //(input of 2D array)
        System.out.println("Enter the elements of 1st matrix;");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        // input of 2nd Matrix;–
        System.out.println("Enter rows and columns of 2nd matrix;");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        int[][] arr2 = new int[r2][c2];

        System.out.println("Enter the elements of 2nd matrix;");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                arr2[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        sc.close();
        // Condition for matrix addition;
        if (r1 != r2 || c1 != c2) {
            System.out.println("Addition is not possible! Dimensions should be equal of both matrices;");
            return;
        }

        // addition of matrices;
        int[][] ans = new int[r1][c1];
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                ans[i][j] = arr[i][j] + arr2[i][j];
            }
            System.out.println();
        }

        // answer output; //(printing 2D-array);
        System.out.println("Matrix after addition;");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
