// Q. Write a function to print the sum of all odd numbers from 1 to n.

package functions;

import java.util.*;

public class SumOfOddNumbersFrom1ToN {

    public static int printOddSum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                sum = sum + i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter a number : ");
        n = sc.nextInt();

        System.out.println("Sum of all Odd is : " + printOddSum(n));
        sc.close();
    }
}
