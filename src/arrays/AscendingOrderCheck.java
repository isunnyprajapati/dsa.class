package arrays;

import java.util.*;

public class AscendingOrderCheck {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int[] num = new int[3];

            boolean isAscending = true;

            System.out.println("Enter three numbers.");
            for (int i = 0; i < 3; i++) {
                num[i] = sc.nextInt();
            }
            for (int i = 0, j = 1; i < 3 && j < 3; i++, j++) {
                if (num[i] > num[j]) {
                    isAscending = false;
                }

            }

            if (isAscending) {
                System.out.println("Given number is in Ascending order.");
            } else {
                System.out.println("Given number is not in Ascending order.");
            }
        }
    }

}
