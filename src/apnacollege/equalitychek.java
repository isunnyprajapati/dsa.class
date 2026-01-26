package apnacollege;
import java.util.Scanner;

public class equalitychek {
    public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
        System.out.println("Enter a");
        int a = sc.nextInt();
        System.out.println("Enter b");
        int b = sc.nextInt();

        if(a == b) {
            System.out.println("Equal");
        } else {
            if(a > b) {
                System.out.println("a is greater");
            } else {
                if(a < b) {
                    System.out.println("a is lesser");
                }
            }
        }
    }
}
