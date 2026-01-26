package recursion;

import java.util.ArrayList;

public class Arraylist_of_all_Indices_of_a_Number {

    static ArrayList<Integer> allIndices(int[] arr, int i, int n) {
        if(i == arr.length) return new ArrayList<Integer>();
        ArrayList<Integer> ans = new ArrayList<>();
        if(arr[i] == n) {
           ans.add(i);
        }
//        ArrayList<Integer> sub-ans = allIndices(arr,++i,4);
//        ans.addAll(sub-ans);
        ans.addAll(allIndices(arr,++i,4));
        return ans;
    }

    public static void main(String[] args) {
        int[] arr =  {2,4,4,3,4};

        ArrayList<Integer> ans = allIndices(arr,0,4);
        for(int i=0; i<ans.size(); i++) {
            System.out.println(ans.get(i));
        }
    }
}
