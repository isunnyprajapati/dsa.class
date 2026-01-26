package recursion;
import java.util.*;

public class Find_Sum_of_Natural_Nums_with_Alternate_Signs {

    static int findSum(int n) {
        if(n == 1) return 1;
        if(n%2 == 0) {
            return (-n) + findSum(n-1);
        } else {
            return n + findSum(n-1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n;");
        int n = sc.nextInt();

        System.out.println(findSum(n));
    }
}
