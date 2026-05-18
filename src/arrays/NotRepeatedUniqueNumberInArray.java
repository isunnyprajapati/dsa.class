package arrays;

import java.util.*;

public class NotRepeatedUniqueNumberInArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;
            System.out.println("Enter Array length;");
            n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Array elements;");
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }

            for (int i = 0; i < arr.length; i++) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        arr[i] = -1;
                        arr[j] = -1;
                    }
                }
            }
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > 0) {
                    System.out.println("Unique element is " + arr[i]);
                } else {
                    System.out.println("no unique element;");
                }
            }
        }
    }
}
