package recursion;

public class Checking_if_Array_is_Sorted {

    static String checkSort(int[] arr, int i) {
        if(i == arr.length-1) return "Array is sorted;";
        if(arr[i] > arr[i+1]){
            return "Array is not sorted;";
        }
        return checkSort(arr,++i);
    }

    public static void main(String[] args) {
        int[] arr = {2,4,5,6,8};

        System.out.println(checkSort(arr,0));
    }
}
