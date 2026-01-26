import java.util.ArrayList;

class Solution {

    public static void main(String[] args) {
        String str = "abcabcbb";
        System.out.println(lengthOfLongestSubstring("au"));
    }

    // longest substring length
    static int lengthOfLongestSubstring(String str) {
        if (str.isEmpty()) return 0;
        if (str.length() == 1) return 1;
        char[] list = new char[str.length()];
        int size = 0; int k = 0;
        for (int i = 0; i < str.length(); i++) {
            if (list[0] == '\u0000') {
                list[k] = str.charAt(i);
                k++;
                continue;
            }
            for (int j = k - 1; j >= 0; j--) {
                if (list[j] == str.charAt(i)) {
                    if (size < k + 1) size = k;
                    k = 0;
                }
            }
            list[k] = str.charAt(i);
            k++;
        }
        return size;
    }
}
