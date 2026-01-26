package apnacollege;

import java.util.Scanner;

public class Ifelse {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Age");
         int Age = sc.nextInt();

         if(Age > 18) {
             System.out.println("Adult");
         } else {
             System.out.println("Not Adult");
         }
    }
}
