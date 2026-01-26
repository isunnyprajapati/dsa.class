package sortingalgorithms;

public class Selection_Sort {

    static void selectionSort(int[] arr) {
        int n = arr.length;
        for(int i = 0; i < n-1; i++) {
            int k = i; // min index
            for(int j = i; j < n; j++) {
                if(arr[j] < arr[k]) {
                    k = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[k];
            arr[k] = temp;
        }
    }
    static void printArray(int[] arr) {
        for (int j : arr) {
            System.out.print(j + " ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {2,1,3,4,5,9,7};
        selectionSort(arr);
        printArray(arr);
    }
}
