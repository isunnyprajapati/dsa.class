package searchingalgorithms.queses;

public class Minimum_In_Rotated_Sorted_Array {

    static int minimumInRotatedSortedArray(int[] arr){
        int l = 0, h = arr.length-1, min = Integer.MAX_VALUE;
        while(l <= h){
            int mid = (l + h) / 2;
            // if search space is already sorted
            // then arr[l] is smaller in that search space;;;
            if (arr[l] <= arr[h]) {
                if(arr[l] <= min) return arr[l];
            }
            // condition for duplicate elements;
            if (arr[l] == arr[mid] && arr[mid] == arr[h]) {
                l++; h--;
                continue;
            }
            if(arr[l] <= arr[mid]){
                if(arr[l] <= min) min = arr[l];
                l = mid + 1;
            } else {
                if(arr[mid] <= min) min = arr[mid];
                h = mid - 1;
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int[] rttdArr = {7, 8, 9, 1, 2, 3, 4, 5, 6};
        System.out.println(minimumInRotatedSortedArray(rttdArr));
    }
}
