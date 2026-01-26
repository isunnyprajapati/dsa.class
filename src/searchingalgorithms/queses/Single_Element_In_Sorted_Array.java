package searchingalgorithms.queses;

public class Single_Element_In_Sorted_Array {

    static int singleElementInSortedArray(int[] arr){
        int l = 0, h = arr.length-1;
        int ans = Integer.MIN_VALUE;
        if(arr.length == 1) return arr[0];
        while(l <= h){
            int  mid = (l + h) / 2;
            // condition for 1st index;;
            if(mid == 0 && arr[mid] != arr[mid+1]){
                ans = arr[mid];
                return arr[mid];
            }
            // condition for last index;;
            if(mid == arr.length-1 && arr[mid] != arr[mid-1]){
                ans = arr[mid];
                return arr[mid];
            }
            // conditions for target element;;
            if (arr[mid] != arr[mid - 1] && arr[mid] != arr[mid + 1]) {
                ans = arr[mid];
                return arr[mid];
            }
            if((mid % 2 != 0 && arr[mid] == arr[mid-1]) || (mid % 2 == 0 && arr[mid] == arr[mid+1])){
                // we are at left and should go to right;;
                l = mid + 1;
            } else {
                // we are at right and should go to left;;
                h = mid - 1;
            }
        }
        return ans;
    }

    static int singleElementInSortedArrayOptimised(int[] arr){
        int l = 1, h = arr.length-2;
        int ans = Integer.MIN_VALUE;
        if(arr.length == 1) return arr[0];
        // edge case for first index;;
        if(arr[0] != arr[1]){
            ans = arr[0];
            return arr[0];
        }
        // edge case for last index;;
        if(arr[arr.length-1] != arr[arr.length-2]){
            ans = arr[arr.length-1];
            return arr[arr.length-1];
        }
        while(l <= h){
            int  mid = (l + h) / 2;
            // conditions for target element;;
            if (arr[mid] != arr[mid - 1] && arr[mid] != arr[mid + 1]) {
                ans = arr[mid];
                return arr[mid];
            }
            if((mid % 2 != 0 && arr[mid] == arr[mid-1]) || (mid % 2 == 0 && arr[mid] == arr[mid+1])){
                // we are at left and should go to right;;
                l = mid + 1;
            } else {
                // we are at right and should go to left;;
                h = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr2 = {1, 1, 2, 2, 3, 3, 4, 5, 5, 6, 6};
        System.out.println(singleElementInSortedArrayOptimised(arr2));
    }
}
