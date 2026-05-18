package functions;

import java.util.*;

public class ToCheckEvenOrNot {

    public static void checkEven(int n) {
        if (n % 2 == 0) {
            System.out.println(n + " is an even number.");
        } else {
            System.out.println(n + " is not an even number.");
        }
        return;
    }

    public static void main(String[] args) {

        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check whether it is prime or not : ");
        n = sc.nextInt();

        checkEven(n);
        sc.close();
    }

}
