package recursion;
import java.util.*;
public class Sum_of_Digits_of_a_Number {
    static int findSum(int n) {
        if(n>=0 && n<=9) {
            return n;
        }
        return n%10 + findSum(n/10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(findSum(n));
    }
}
