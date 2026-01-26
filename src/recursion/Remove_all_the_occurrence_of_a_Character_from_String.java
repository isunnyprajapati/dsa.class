package recursion;

public class Remove_all_the_occurrence_of_a_Character_from_String {

    static String removeChar2(String str) {
        if(str.isEmpty()) return "";
        String ans = "";
        if(str.charAt(0) != 'n') {
            ans += str.charAt(0);
        }
        ans += removeChar2(str.substring(1));
        return ans;
    }
    static String removeChar(String str, int i) {
        if(i == str.length()) return "";
        String ans = "";
        if(str.charAt(i) != 'n') {
            ans += str.charAt(i);
        }
        ans += removeChar(str,++i);
        return ans;
    }

    public static void main(String[] args) {
        String str = "Sunny";

//        System.out.println(removeChar(str,0));
//        System.out.println(removeChar2(str));
    }
}
