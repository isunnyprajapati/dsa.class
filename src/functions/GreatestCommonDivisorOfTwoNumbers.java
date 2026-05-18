// Q. Write a function that calculates the Greatest Common Divisor of 2 numbers.

package functions;

import java.util.*;

public class GreatestCommonDivisorOfTwoNumbers {

    public static int greatestCommonDevisor(int a, int b) {

        if (a > b) {
            for (int i = b; i >= 1; i--) {
                int fora = a % i;
                int forb = b % i;

                if (fora == 0 && forb == 0) {
                    System.out.println("Greatest Common devisor is : " + i);
                    break;
                }
            }
        }
        if (b > a) {
            for (int i = a; i >= 1; i--) {
                int fora = a % i;
                int forb = b % i;

                if (fora == 0 && forb == 0) {
                    System.out.println("Greatest Common devisor is : " + i);
                    break;
                }
            }
        }

        // OR ANOTHER METHOD IS..
        //
        // Scanner sc = new Scanner(System.in);
        // int n1 = sc.nextInt();
        // int n2 = sc.nextInt();
        //
        //
        // while(n1 != n2) {
        // if(n1>n2) {
        // n1 = n1 - n2;
        // } else {
        // n2 = n2 - n1;
        // }
        // }
        // System.out.println("GCD is : "+ n2);

        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;
        System.out.println("Enter two numbers");
        a = sc.nextInt();
        b = sc.nextInt();

        greatestCommonDevisor(a, b);
        sc.close();
    }
}
