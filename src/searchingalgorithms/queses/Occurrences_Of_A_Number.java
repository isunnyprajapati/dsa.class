package searchingalgorithms.queses;

public class Occurrences_Of_A_Number {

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

    static int countOccurrenceOfANumber(int[] arr, int x) {
        int first = firstOccurrence(arr,x,0,arr.length-1,-1);
        if(first == -1) return 0;
        int last = lastOccurrence(arr,x,0,arr.length-1,-1);
        return last - first + 1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 3, 5, 6, 6, 7, 9, 9, 10};
        System.out.println(countOccurrenceOfANumber(arr, 11));
    }
}
