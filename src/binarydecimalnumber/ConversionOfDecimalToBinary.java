package binarydecimalnumber;

import java.util.*;
import static java.lang.Math.pow;

public class ConversionOfDecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter decimal value;");
        int decimal = sc.nextInt();
        double ans = 0;
        int i = 0;
        while (decimal > 0) {
            int n = decimal % 2;
            ans += n * pow(10, i);
            i++;
            decimal = decimal / 2;
        }
        System.out.println("Binary value is " + ans);
        sc.close();
    }
}
