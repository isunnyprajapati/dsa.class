package _2Darrays;

import java.util.*;

public class FindSumInMatrixByCoordinates {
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

        int sum = 0;
        for (int i = l1; i <= l2; i++) {
            for (int j = r1; j <= r2; j++) {
                sum += arr[i][j];
            }
        }
        System.out.println("Sum is " + sum);
        sc.close();
    }
}
