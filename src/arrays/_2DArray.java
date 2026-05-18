package arrays;

import java.util.*;

public class _2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of rows;");
        int rows = sc.nextInt();
        System.out.println("enter the no of columns;");
        int columns = sc.nextInt();
        int[][] numbers = new int[rows][columns];

        // for input;
        System.out.println("Enter numbers or elements of a 2D array;");
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                numbers[i][j] = sc.nextInt();
            }
        }
        // for output;
        System.out.println("Here is all your elements;");
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
