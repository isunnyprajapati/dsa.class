package recursion;

import java.util.*;

public class PrintNTo1NaturalNumbers {

    static void printDecreasing(int n) {
        if (n == 1) {
            System.out.println(n);
            return;
        }

        // Self work;
        System.out.println(n);

        // Recursive work;
        printDecreasing(n - 1);

    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter n;");
            int n = sc.nextInt();

            printDecreasing(n);
        }

    }
}
