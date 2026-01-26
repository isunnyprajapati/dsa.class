package recursion;

import java.util.ArrayList;

public class Find_Subsequences {

    static ArrayList<String> getSSQ(String str) {
        ArrayList<String> ans = new ArrayList<>();
        if(str.isEmpty()) {
            ans.add("");
            return ans;
        }
        ArrayList<String> smallans = getSSQ(str.substring(1));
        for(int i=0; i< smallans.size(); i++){
            ans.add(smallans.get(i));
            ans.add(str.charAt(0) + smallans.get(i));
        }
        return ans;
    }

    public static void main(String[] args) {
        String str = "abc";

        ArrayList<String> l1 = getSSQ(str);
        for(int i=0; i<l1.size(); i++) {
            System.out.println(l1.get(i));
        }
    }
}
