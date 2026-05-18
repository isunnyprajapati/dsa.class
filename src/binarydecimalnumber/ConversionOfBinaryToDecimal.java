package binarydecimalnumber;

import java.util.*;
import static java.lang.Math.pow;

public class ConversionOfBinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter binary value;");
        int binary = sc.nextInt();
        double ans = 0; // Converted decimal number;
        int i = 0;
        while (binary > 0) {
            int n = binary % 10;
            ans += n * pow(2, i);
            i++;
            binary = binary / 10;
        }
        System.out.println("Decimal value is : " + ans);
        sc.close();
    }
}
