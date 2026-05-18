package arrays;

import java.util.*;

public class SpiralMatrixAsOutput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col;
        System.out.println("Enter the number of rows;");
        row = sc.nextInt();
        System.out.println("Enter the number of columns;");
        col = sc.nextInt();
        int[][] matrix = new int[row][col];
        sc.close();
    }
}
