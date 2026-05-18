package recursion;

import java.util.*;

public class KMultiplesOfANumber {
    static void findMultiples(int n, int k) {
        if (k == 1) {
            System.out.print(n + " ");
            return;
        }
        findMultiples(n, k - 1);
        System.out.print(n * k + " ");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter number;");
            int n = sc.nextInt();
            System.out.println("Enter multiple number;");
            int k = sc.nextInt();

            findMultiples(n, k);
        }
    }
}
