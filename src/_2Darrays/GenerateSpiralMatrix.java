package _2Darrays;

import java.util.*;

public class GenerateSpiralMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter rows and columns of matrix;");
        // int r = sc.nextInt();
        // int c = sc.nextInt();
        // int[][] arr = new int[r][c];
        //
        // //input of Matrix;
        // System.out.println("Enter the elements of matrix;");
        // for(int i=0; i<r; i++){
        // for(int j=0; j<c; j++){
        // arr[i][j] = sc.nextInt();
        // }
        // System.out.println();
        // }
        System.out.println("Enter n;");
        int n = sc.nextInt();
        int[][] arr = new int[n][n];

        // For spiral Matrix;
        int toprow = 0, bottomrow = n - 1, leftcol = 0, rightcol = n - 1;
        int totalelements = 0;
        int num = 1;
        while (totalelements < n * n) {

            // 1st row -> lefcol to rigthcol;
            for (int j = leftcol; j <= rightcol && totalelements < n * n; j++) {
                // System.out.print(arr[toprow][j]+" ");
                arr[toprow][j] = num;
                num++;
                totalelements++;
            }
            toprow++;

            // last col -> toprow to bottomrow;
            for (int i = toprow; i <= bottomrow && totalelements < n * n; i++) {
                // System.out.print(arr[i][rightcol]+" ");
                arr[i][rightcol] = num;
                num++;
                totalelements++;
            }
            rightcol--;

            // last row -> rightcol to leftcol;
            for (int j = rightcol; j >= leftcol && totalelements < n * n; j--) {
                // System.out.print(arr[bottomrow][j]+" ");
                arr[bottomrow][j] = num;
                num++;
                totalelements++;
            }
            bottomrow--;

            // 1st col -> bottomrow to toprow;
            for (int i = bottomrow; i >= toprow && totalelements < n * n; i--) {
                // System.out.print(arr[i][leftcol]+" ");
                arr[i][leftcol] = num;
                num++;
                totalelements++;
            }
            leftcol++;

        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
