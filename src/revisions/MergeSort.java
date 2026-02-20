package revisions;

class MergeSort
{

    public static void main(String[] agrs)
    {
        int[] arr = {3,2,1,5,6,8,4,2};
        int[] ans = mergeSort(arr);
    }

    static int[] mergeSort(int[] arr)
    {
        return mergeSortImp(arr, 0, arr.length - 1);
    }

    private static int[] mergeSortImp(int[] arr, int left, int right)
    {
        if (left == right) return arr;
        int midp = (left + right) / 2;
        arr = mergeSortImp(arr, left, midp);
        arr = mergeSortImp(arr, midp + 1, right);
        return arr;
    }
}