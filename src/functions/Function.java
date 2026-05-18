package functions;

import java.util.*;

public class Function {

    public static void printMyName(String name) {
        System.out.println("Here is your output : " + name);
        return;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your input word : ");
        String name = sc.nextLine();
        printMyName(name);
        sc.close();
    }
}
