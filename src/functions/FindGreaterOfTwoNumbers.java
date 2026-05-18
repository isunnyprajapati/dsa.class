// Q. Enter 3 numbers from the user & make a function to print their average.

package functions;

import java.util.*;

public class FindGreaterOfTwoNumbers {

    public static void printGreater(float a, float b) {
        if (a > b) {
            System.out.println("Greater is : " + a);
        } else if (b > a) {
            System.out.println("Greater is : " + b);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float a, b;
        System.out.print("Enter two numbers to find greater numbers : ");
        a = sc.nextFloat();
        b = sc.nextFloat();

        printGreater(a, b);
        sc.close();
    }
}
