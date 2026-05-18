package arrays;

import java.util.*;

public class SearchForANumberInArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the size of array : ");
            int size = sc.nextInt();
            int[] numbers = new int[size];

            // Rather than 'size' variable we can use 'numbers.length' to find array's
            // length.

            for (int i = 0; i < size; i++) {
                System.out.print("Enter value for index " + i + " : ");
                numbers[i] = sc.nextInt();
            }
            System.out.print("Enter the value you want to search : ");
            int x = sc.nextInt();

            for (int i = 0; i < size; i++) {
                if (numbers[i] == x) {
                    System.out.println("Your value found at index : " + i);
                    break;
                }
            }
        }
    }
}
