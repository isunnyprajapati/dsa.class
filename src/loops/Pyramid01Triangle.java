package loops;

import java.util.*;

public class Pyramid01Triangle {
    public static void main(String[] args) {
        int n;
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the numbers of row : ");
            n = sc.nextInt();
        }
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                for (int j = 1; j <= i; j++) {
                    if (j % 2 == 0) {
                        System.out.print(1);
                    } else {
                        System.out.print(0);
                    }
                }
            } else if (i % 2 != 0) {
                for (int j = 1; j <= i; j++) {
                    if (j % 2 == 0) {
                        System.out.print(0);
                    } else {
                        System.out.print(1);
                    }
                }
            }
            System.out.println();
        }
    }
}
