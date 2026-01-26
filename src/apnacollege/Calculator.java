package apnacollege;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the raw Calculator\nPlease enter any two numbers.");

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("How do want to calculate it?");
        System.out.println("For addition enter 1\nFor substraction enter 2\n" +
                "For multiplication enter 3\nFor division enter 4\nFor remender enter 5");

        int what = sc.nextInt();

        int x = a + b;
        int m = a * b;
        int s = a - b;
        int d = a / b;
        int r = a % b;

        switch(what){
            case 1 :
                System.out.println(x);
                break;
            case 2 :
                System.out.println(s);
                break;
            case 3 :
                System.out.println(m);
                break;
            case 4 :
                System.out.println(d);
                break;
            case 5 :
                System.out.println(r);
                break;
            default :
                System.out.println("Invalid Input");
        }

    }
}
