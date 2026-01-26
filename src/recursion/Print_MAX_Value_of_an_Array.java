package recursion;

public class Print_MAX_Value_of_an_Array {

    static int printMax(int[] arr, int i, int max) {
        if(i == arr.length) return max;
        if(arr[i] > max) {
            max = arr[i];
        }
       return printMax(arr,++i,max);
    }
    static int printMax2(int[] arr, int i) {
        if(i == arr.length-1) return arr[i];
        int ans = printMax2(arr, ++i);
//        return Math.max(arr[i],ans); // A quick comparison by using method;
        if(arr[i] > ans) {
            ans = arr[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {3,5,4,6,9,7};
//        int max = Integer.MIN_VALUE; //letting it max;

//        System.out.println(printMax(arr,0,max));
        System.out.println(printMax2(arr,0));
    }
}
