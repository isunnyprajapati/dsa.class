//Q. Write a function that takes in the radius as input and returns the
//   circumference of a circle.

package functions;

import java.util.*;

public class CircumferenceOfCircle {

    public static float calculateCircum(float a) {
        double circum = 2 * 3.14 * a;
        System.out.println("Circumferance is : " + circum + " Units");

        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float r;
        System.out.print("Enter the radius of circle : ");
        r = sc.nextFloat();

        calculateCircum(r);
        sc.close();
    }
}
