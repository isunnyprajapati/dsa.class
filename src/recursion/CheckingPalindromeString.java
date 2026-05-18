package recursion;

import java.util.*;

public class CheckingPalindromeString {
    // Method 1st by reversing and comparing with original string;
    // Con --> Time complexity = O(n^2);
    static String reverseString(String str) {
        if (str.isEmpty())
            return "";
        String ans = reverseString(str.substring(1));
        return ans + str.charAt(0);
    }

    // Method 2nd by recursion;
    // Pro --> Time complexity = O(n);
    static boolean palindrome(String str, int i, int j) {
        if (i >= j)
            return true;
        return (str.charAt(i) == str.charAt(j) && palindrome(str, i + 1, j - 1));

        /*
         * Or we can do it by this code block too but, it's a bit longer;
         * if(i >= j) return true;
         * boolean ans = palindrome(str,i+1,j-1);
         * if(str.charAt(i) != str.charAt(j)) {
         * ans = false;
         * }
         * return ans;
         */
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string;");
        String name = sc.nextLine();
        // Method 1st;
        String rev = reverseString(name);
        if (name.equals(rev)) {
            System.out.printf("Yes, %s is Palindrome;", name);
        } else {
            System.out.printf("No, %s is not Palindrome;", name);
        }
        System.out.println();

        // Method 2nd;
        if (palindrome(name, 0, name.length() - 1)) {
            System.out.printf("Yes, %s is Palindrome;", name);
        } else {
            System.out.printf("No, %s is not Palindrome;", name);
        }
        sc.close();
    }
}
