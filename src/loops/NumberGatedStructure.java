package loops;

import java.util.*;

/* 1234321
   123 321
   12   21
   1     1

 */
public class NumberGatedStructure {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter the number of rows;");
            n = sc.nextInt();

            for (int i = 0; i < n; i++) {
                for (int j = 1; j <= n - i; j++) {
                    System.out.print(j);
                }
                for (int j = 1; j <= i; j++) {
                    System.out.print(" ");
                }
                for (int j = n - (n - i); j >= 1; j--) {
                    System.out.print(j);
                }
                System.out.println();
            }
        }
    }
}
