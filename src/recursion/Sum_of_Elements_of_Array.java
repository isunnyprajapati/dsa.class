package recursion;

public class Sum_of_Elements_of_Array {

    static int arraySum(int[] arr, int i) {
        if(i == arr.length) return 0;
        return arr[i] + arraySum(arr,++i);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,6,3,6,9};
        System.out.println(arraySum(arr, 0));
    }
}
