package recursion;

public class Searching_for_a_value_in_Array {

    static int searchIndex(int[] arr, int i, int n) {
        if(i == arr.length) return -1;
        if(arr[i] == n) {
            return i;
        }
        return searchIndex(arr, ++i,n);
    }
    static String searchNum(int[] arr, int i, int n) {
        if(i == arr.length) return "No";
        if(arr[i] == n) {
            return "Yes";
        }
       return searchNum(arr, ++i,n);
    }

    public static void main(String[] args) {
        int[] arr = {2,3,1,5,7,9};
        //For searching number;
        System.out.println(searchNum(arr, 0, 7));
        //For searching index;
        System.out.println(searchIndex(arr, 0, 7));
    }
}
