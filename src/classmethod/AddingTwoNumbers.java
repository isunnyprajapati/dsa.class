package classmethod;

import java.util.*;

class Algebra {
    int add(int a, int b) {
        int sum = a + b;
        return sum;
    }
}

public class AddingTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;
        System.out.println("Enter a;");
        a = sc.nextInt();
        System.out.println("Enter b;");
        b = sc.nextInt();

        Algebra obj = new Algebra();
        int ans = obj.add(a, b);
        System.out.println("Sum is " + ans);
        sc.close();
    }
}
