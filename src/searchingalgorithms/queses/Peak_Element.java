package searchingalgorithms.queses;

public class Peak_Element {

    static int peakElement(int[] arr){
        int l = 1, h = arr.length-2;
        int peak = Integer.MAX_VALUE;
        // case when array length is one(1);;
        if(arr.length == 1) return arr[0];
        // case for 1st index;;
        if(arr[0] > arr[1]){
            return arr[0];
        }
        // case for last index;;
        if(arr[arr.length-1] > arr[arr.length-2]){
            return arr[arr.length-1];
        }
        while(l <= h){
            int mid = (l + h) / 2;
            // case for target element;;
            if(arr[mid-1] < arr[mid] && arr[mid] > arr[mid+1]){
                peak = arr[mid];
                return arr[mid];
            }
            // conditions for elimination;;
            if(arr[mid-1] <= arr[mid] && arr[l] <= arr[mid]){
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }
        return peak;
    }

    public static void main(String[] args) {
        int[] peaky = {1, 2, 3, 4, 5, 6, 7, 8, 5, 1};
        System.out.println(peakElement(new int[] {1,5,1,2,1}));
    }
}
