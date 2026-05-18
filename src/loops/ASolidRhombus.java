package loops;

import java.util.*;

public class ASolidRhombus {
    public static void main(String[] args) {
        int row;
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of rows : ");
            row = sc.nextInt();
        }
        int colm = (row * 2) - 1;
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= (colm / 2 + 1) - i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= row; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
