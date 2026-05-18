package functions;

import java.util.*;

public class ToPrintTheTableOfANumber {

    public static void printTable(int n) {
        for (int i = 1; i <= 10; i++) {
            int table = n * i;
            System.out.println(table);
        }
    }

    public static void main(String[] args) {
        int n;
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a number to print its Table : ");
            n = sc.nextInt();
        }
        printTable(n);

    }
}
