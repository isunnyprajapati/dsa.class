package searchingalgorithms.queses;

public class Search_in_Rotated_Array_With_Duplicates {

    static int searchInRotatedArrayWithDuplicates(int[] arr, int target){
        int l = 0, h = arr.length-1, idx = -1;
        while(l <= h){
            int mid = (l + h) / 2;
            if(arr[mid] == target) return mid;
            if (arr[l] == arr[mid] && arr[mid] == arr[h]) {
                l++; h--;
                continue;
            }
            if(arr[l] <= arr[mid]) {
                if(arr[l] <= target && target <= arr[mid]) {
                    h = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                if(arr[mid] <= target && target <= arr[h]){
                    l = mid + 1;
                } else {
                    h = mid - 1;
                }
            }
        }
        return idx;
    }

    public static void main(String[] args) {
        int[] rttdArr = {7, 8, 9, 1, 2, 3, 4, 5, 6};
        System.out.println(searchInRotatedArrayWithDuplicates(rttdArr,9));
    }
}
