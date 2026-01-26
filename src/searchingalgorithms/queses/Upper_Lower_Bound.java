package searchingalgorithms.queses;

public class Upper_Lower_Bound {

    static int upperBound(int[] arr, int target, int l, int h, int ans) {
        if (l == h) return ans;
        int mid = (l + h) / 2;
        if (arr[mid] <= target) {
            ans = mid;
            return upperBound(arr, target, mid + 1, h, ans);
        } else {
            return upperBound(arr, target, l, mid - 1, ans);
        }
    }

    static int lowerBound(int[] arr, int target, int l, int h, int ans){
        if (l == h) return ans;
        int mid = (l + h) / 2;
        if (arr[mid] >= target) {
            ans = mid;
            return lowerBound(arr, target, l, mid - 1, ans);
        } else {
            return lowerBound(arr, target, mid + 1, h, ans);
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 3, 5, 6, 6, 7, 9, 9, 10};
        System.out.println(lowerBound(arr, 6, 0, arr.length - 1, arr.length));
        System.out.println(upperBound(arr, 6, 0, arr.length - 1, arr.length));
    }
}
