package functions;

import java.util.*;

public class ToCheckAPrimeNumber {

    public static void primeNumber(int n) {
        for (int i = 2; i < n; i++) {
            // int prime = n%i;
            if (n % i == 0) {
                System.out.println(n + " is not a prime numbers.");
                break;
            } else if (i == (n - 1) && n % i != 0) {
                System.out.println(n + " is a prime number.");
            }
        }
        return;
    }

    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check whether it is prime or not : ");
        n = sc.nextInt();

        primeNumber(n);
        sc.close();
    }
}
