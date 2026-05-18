//Q. Two numbers are entered by the user, x and n. Write a function to find
//   the value of one number raised to the power of another i.e. 𝑥 to power n .

package functions;

import java.util.*;
import java.lang.Math;

public class FindXPowerN {

    public static double findPow(int x, int n) {
        double pow = (Math.pow(x, n));
        System.out.println("Answer is : " + pow);
        return 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int x, n;
        System.out.print("Enter value x : ");
        x = sc.nextInt();
        System.out.print("Enter power n : ");
        n = sc.nextInt();

        findPow(x, n);
        sc.close();
    }
}
