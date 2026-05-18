// Q. Enter 3 numbers from the user & make a function to print their average.

package functions;

import java.util.*;

public class AverageOfThreeNumbers {
    static float calculateAverage(float a, float b, float c) {
        // float average = (a+b+c)/3;
        // System.out.println(average);
        return (a + b + c) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // AverageOfThreeNumbers obj = new AverageOfThreeNumbers();
        float a, b, c;
        System.out.println("Enter three Numbers to find their average");
        a = sc.nextFloat();
        b = sc.nextFloat();
        c = sc.nextFloat();

        System.out.println("Average is : " + calculateAverage(a, b, c));
        sc.close();
    }
}
