package arrays;

import java.util.*;

public class FindMaximumAndMinimumNumber {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        }
        int[] num = { 12, 34, 43, 23, 5, 65, 78, 9, 90, 54 };

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < num.length; i++) {
            if (num[i] < min) {
                min = num[i];
            }
            if (num[i] > max) {
                max = num[i];
            }
        }

        System.out.println(max + " is largest number.");
        System.out.println(min + " is smallest number.");

        // Self Solved Method...
        // int min = num[0];
        // int max = num[0];
        //
        // for(int j=0; j<num.length; j++){
        // if(max<=num[j]){
        // max = num[j];
        // }
        // if(min>=num[j]){
        // min = num[j];
        // }
        // }
        // System.out.println(max + " is largest number.");
        // System.out.println(min + " is smallest number.");

    }
}
