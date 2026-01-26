package recursion;

public class Last_Index_of_Target_in_Array {
    // Method 1;
    static int findLastIndex(int[] arr, int i, int n) {
        if(i == -1) return -1;
        if(arr[i] == n) {
            return i;
        }
        return findLastIndex(arr,--i,n);
    }
    // Method 2;
    static int findLastIndex2(int[] arr, int i, int n) {
        if(i == arr.length) return -1;
        int x = findLastIndex2(arr,i+1,n);
        if(arr[i] == n) {
            return i;
        }
        return x;
    }

    public static void main(String[] args) {
        int[] arr = {2,4,5,3,5,7};

        System.out.println(findLastIndex(arr,arr.length-1,5)); // 1st method call;
        System.out.println(findLastIndex2(arr,0,5)); // 2nd method call;
    }
}
