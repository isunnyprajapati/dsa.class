package apnacollege;
import java.util.Scanner;

public class SwappingNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int x = sc.nextInt();
        System.out.print("Enter the second number : ");
        int y = sc.nextInt();

        int temp = x;
        x = y;
        y = temp;

        //x--;
        //--x;
        y = x;
//        x = x + y;
//        y = x - y;
//        x = x - y;
        System.out.print("The first number is : ");
        System.out.println(x--);
        System.out.print("The second number is : ");
        System.out.println(y);
        System.out.print("The first number is : ");
        System.out.println(x);


    }
}

