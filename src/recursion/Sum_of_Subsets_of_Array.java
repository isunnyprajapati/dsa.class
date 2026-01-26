package recursion;

public class Sum_of_Subsets_of_Array {
    static void printSSQSum(int[] arr, int i,int ans) {
        if(i == arr.length) {
            System.out.println(ans);
            return;
        }
        int curr = arr[i];
        printSSQSum(arr,i+1,ans+curr);
        printSSQSum(arr,i+1,ans);
    }

    public static void main(String[] args) {
        int[] arr = {2,4,5};
        int ans = 0;
        printSSQSum(arr,0,ans);
    }
}
