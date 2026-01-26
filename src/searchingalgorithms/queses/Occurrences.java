package searchingalgorithms.queses;

import java.util.Arrays;

public class Occurrences {

    static int[] occurrence(int[] arr, int target){
        int idx = -1;
        int first = firstOccurrence(arr, target, 0, arr.length - 1, idx);
        if(first == -1) return new int[] {-1, -1};
        return new int[] {first, lastOccurrence(arr, target, 0, arr.length - 1, idx)};

        //-->> Another method using upper & lower bound;

//        int lb = lowerBound(arr,target,0,arr.length-1,-1);
//        if(lb == -1 || arr[lb] != target) return new int[] {-1, -1};
//        return new int[] {lb, upperBound(arr,target,0,arr.length-1,-1)};
    }

    static int lastOccurrence(int[] arr, int target, int l, int h, int idx) {
        if(l > h) return idx;
        int mid = (l + h) / 2;
        if(arr[mid] == target){
            idx = mid;
            return lastOccurrence(arr, target, mid + 1, h, idx);
        }
        else if(arr[mid] > target){
            return lastOccurrence(arr, target, l, mid - 1, idx);
        }
        else if(arr[mid] < target){
            return lastOccurrence(arr, target, mid + 1, h, idx);
        }
        return idx;
    }

    static int firstOccurrence(int[] arr, int target, int l, int h, int idx) {
        if (l > h) return idx;
        int mid = (l + h) / 2;
        if (arr[mid] == target) {
            idx = mid;
            return firstOccurrence(arr, target, l, mid - 1, idx);
        } else if (arr[mid] > target) {
            return firstOccurrence(arr, target, l, mid - 1, idx);
        } else if (arr[mid] < target) {
            return firstOccurrence(arr, target, mid + 1, h, idx);
        }
        return idx;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 3, 5, 6, 6, 7, 9, 9, 10};
        int[] rttdArr = {7, 8, 9, 1, 2, 3, 4, 5, 6};
        System.out.println(Arrays.toString(occurrence(arr, 6)));
    }
}
