package functions;

import java.util.*;

public class CalculateSumByFunction {

    public static int calculateSum(int a, int b) {
        int sum = a + b;
        return sum;
    }

    public static int calculateProduct(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = calculateSum(a, b);
        System.out.println("Sum is : " + sum);

        // int prod = calculateProduct(a,b);
        System.out.println("Product is : " + calculateProduct(a, b));
        sc.close();
    }
}
