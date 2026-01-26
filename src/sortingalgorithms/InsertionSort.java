package sortingalgorithms;

public class InsertionSort {

    static void insertionSort(int[] arr) {
        int n = arr.length;
        int count = 0;
        for(int i = 1; i<n; i++) {
            for(int j = i; j>0; j--) {
                if(arr[j] < arr[j-1]) {
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                } else {
                    break;
                }
                count++;
            }
        }
        System.out.println("Iteration & swap counts " + count);
    }
    static void printArray(int[] arr) {
        for(int i : arr) {
            System.out.print(i + " ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {3,8,4,7,6,3,5,9};
        int[] arr2 = {8,7,6,5,4,3,2,1};
        int[] arr3 = {1,2,3,9,8,7,4,6};
        insertionSort(arr3);
        printArray(arr3);
    }
}
