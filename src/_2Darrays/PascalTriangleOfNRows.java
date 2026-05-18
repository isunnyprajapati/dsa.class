package _2Darrays;

import java.util.*;

public class PascalTriangleOfNRows {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter n;");
        n = sc.nextInt();
        int[][] ans = new int[n][];

        // for jagged array;
        for (int i = 0; i < n; i++) {
            // ith row has i+1 columns;
            ans[i] = new int[i + 1];
            // 1st and last elements o every row is q;
            ans[i][0] = ans[i][i] = 1;

            // for pascal triangle;
            for (int j = 1; j < i; j++) {
                ans[i][j] = ans[i - 1][j] + ans[i - 1][j - 1];
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i + 1; j++) {
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
