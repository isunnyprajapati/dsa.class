package revisions;

class MergeSort {

    public static void main(String[] agrs) {
        int[] arr = { 3, 2, 1, 5, 6, 8, 4, 2 };
        mergeSort(arr);
    }

    static void mergeSort(int[] arr) {
        mergeSortImp(arr, 0, arr.length - 1);
    }

    static void mergeSortImp(int[] arr, int left, int right) {
        if (left == right)
            return;
        int mid = (left + right) / 2;
        mergeSortImp(arr, left, mid);
        mergeSortImp(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int[] arr1 = new int[10];
        int[] arr2 = new int[10];
    }
}