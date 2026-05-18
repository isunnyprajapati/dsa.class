package recursion;

import java.util.*;

public class Print1ToNNaturalNumbers {

    static void printIncreasing(int n) {
        // Base case;
        if (n == 1) {
            System.out.println(n);
            return;
        }

        // Recursive work;
        printIncreasing(n - 1);

        // Self work;
        System.out.println(n);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter n;");
            int n = sc.nextInt();

            printIncreasing(n);
        }

    }
}
