package _2Darrays;

import java.util.*;

public class TransposeOfAMatrix {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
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
            // Transposing matrix,But it works only in square matrix. For rectangular matrix
            // use a helping matrix too.
            for (int i = 0; i < r; i++) {
                for (int j = i; j < c; j++) {
                    int temp = 0;
                    temp = arr[i][j];
                    arr[i][j] = arr[j][i];
                    arr[j][i] = temp;
                }
                System.out.println();
            }
            // printing Array;
            for (int i = 0; i < c; i++) {
                for (int j = 0; j < r; j++) {
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
