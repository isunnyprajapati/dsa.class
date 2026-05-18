package recursion;

import java.util.*;

public class FindingPPowerOfQ {

    static int findPower(int p, int q) {
        if (q == 0)
            return 1;
        return p * findPower(p, q - 1);
    }

    // For better time and complexity;
    static int findPower2(int p, int q) {
        if (q == 0)
            return 1;
        int smallPow = findPower2(p, q / 2);
        if (q % 2 == 0) { // for even;
            return smallPow * smallPow;
        } else { // for odd;
            return smallPow * smallPow * p;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number;");
        int p = sc.nextInt();
        System.out.println("Enter power;");
        int q = sc.nextInt();

        System.out.println(findPower(p, q)); // Bad time complexity;
        System.out.println(findPower2(p, q)); // Good time complexity;
        sc.close();
    }

}
