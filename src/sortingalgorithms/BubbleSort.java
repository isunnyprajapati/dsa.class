package sortingalgorithms;

public class BubbleSort {

    static void bubbleSort(int[] arr) {
        int n = arr.length;
        int count = 0;
        for(int i=0; i<n-1; i++) {
            boolean flag = false;
            for(int j = 1; j<n-i; j++) {
                if(arr[j-1] > arr[j]) {
                    int temp = arr[j-1];
                    arr[j-1] = arr[j];
                    arr[j] = temp;
                    flag = true;
                }
                count++;
            }
            if(!flag) {
                return;
            }
        }
    }
    static void printArray(int[] arr) {
        for (int j : arr) {
            System.out.print(j + " ");
        }
    }
    public static void main(String[] args) {
        int [] arr = {2,1,3,4,5,6,7};

        bubbleSort(arr);
        printArray(arr);
    }
}
