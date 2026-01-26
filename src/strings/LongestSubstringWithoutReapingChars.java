package strings;

import java.util.ArrayList;

public class LongestSubstringWithoutReapingChars {

    public static void main(String[] args) {

    }

    static int lengthOfLongestSubstring(String str) {
        ArrayList<Character> list = new ArrayList<Character>();
        for (int i = 0; i < str.length(); i++) {
            if (list.isEmpty()) {
                list.add(str.charAt(i));
                continue;
            }
            boolean found = false;
            for (int j = list.size() - 1; j >= 0; j--) {
                if (str.charAt(i) == list.get(j)) found = true;
            }
            if (!found) list.add(str.charAt(i));
        }
        return list.size();
    }
}
