package arrays;

import java.util.*;

public class InputsInArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter size of array : ");
            int size = sc.nextInt();
            int[] numbers = new int[size];

            // input
            for (int i = 0; i < size; i++)
                numbers[i] = sc.nextInt();

            // output
            for (int i = 0; i < size; i++)
                System.out.println(numbers[i]);
        }

    }
}
