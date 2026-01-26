package recursion;

public class Reverse_of_a_String {
    // Method 1;
    static String reverseString(String str) {
        if(str.isEmpty()) return "";
        String ans = reverseString(str.substring(1));
        return ans+str.charAt(0);
    }
    // Method 2;
    static String reverseString2(String str,int i) {
        if(i == str.length()) return "";
        String ans = reverseString2(str, i+1);
        return ans+str.charAt(i);
    }

    public static void main(String[] args) {
        String name = "Sunny";

        System.out.println(reverseString(name)); // 1st method call;
        System.out.println(reverseString2(name,0)); // 2nd method call;
    }
}
