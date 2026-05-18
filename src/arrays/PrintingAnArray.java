package arrays;

import java.util.*;

public class PrintingAnArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int size;
            System.out.print("How many names or words you have to enter : ");
            size = sc.nextInt();
            String[] name = new String[size];

            System.out.println("Enter you names or words whatever it is below.");
            for (int i = 0; i < size; i++) {
                name[i] = sc.nextLine();
            }
            System.out.print("Here's you names or words whatever it is ==> ");
            for (int i = 0; i < size; i++) {
                System.out.print(name[i] + "  ");
            }
        }

    }

}
