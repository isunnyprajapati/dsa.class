package loops;

import java.util.*;
/*
   4 4 4 4 4 4 4   4 => 1st row, last row, 1st colm, last colm
   4 3 3 3 3 3 4   3 => 2nd row, 2nd last row, 2nd colm, 2nd last colm
   4 3 2 2 2 3 4   2 => 3rd row, 3rd last row, 3rd colm, 3rd last colm
   4 3 2 1 2 3 4
   4 3 2 2 2 3 4
   4 3 3 3 3 3 4
   4 4 4 4 4 4 4
 */

public class NumberPyramidUpwardView {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter a number ");
            n = sc.nextInt();
            int row = 2 * n - 1;
        }

    }
}
