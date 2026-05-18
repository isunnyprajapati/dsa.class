package _2Darrays;

import java.util.*;

/*

   // This question can be solved by 2 methods;
   1st is by using a helping matrix as solved below.
   And 2nd method is by Transposing the matrix and Reversing each row;
     ==>> 1. Transpose
          2. Reverse each row

 */
public class RotatingAMatrix {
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
        // for rotation;
        int[][] ans = new int[r][c];
        for (int i = 0, j = c - 1; i < r && j >= 0; i++, j--) {
            for (int k = 0; k < c; k++) {
                // int temp = 0;
                // temp = arr[i][k];
                ans[k][j] = arr[i][k];
                // arr[k][j] = ans[i][k];
            }
        }
        // printing array;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
