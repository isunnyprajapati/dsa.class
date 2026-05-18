package _2Darrays;

import java.util.*;

public class SpiralMatrixTraversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and columns of matrix;");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] arr = new int[r][c];

        // input of Matrix;
        System.out.println("Enter the elements of matrix;");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        // For spiral Matrix;
        int toprow = 0, bottomrow = r - 1, leftcol = 0, rightcol = c - 1;
        int totalelements = 0;
        while (totalelements < r * c) {

            // 1st row -> lefcol to rigthcol;
            for (int j = leftcol; j <= rightcol && totalelements < r * c; j++) {
                System.out.print(arr[toprow][j] + " ");
                totalelements++;
            }
            toprow++;

            // last col -> toprow to bottomrow;
            for (int i = toprow; i <= bottomrow && totalelements < r * c; i++) {
                System.out.print(arr[i][rightcol] + " ");
                totalelements++;
            }
            rightcol--;

            // last row -> rightcol to leftcol;
            for (int j = rightcol; j >= leftcol && totalelements < r * c; j--) {
                System.out.print(arr[bottomrow][j] + " ");
                totalelements++;
            }
            bottomrow--;

            // 1st col -> bottomrow to toprow;
            for (int i = bottomrow; i >= toprow && totalelements < r * c; i--) {
                System.out.print(arr[i][leftcol] + " ");
                totalelements++;
            }
            leftcol++;

        }
        sc.close();
    }
}
