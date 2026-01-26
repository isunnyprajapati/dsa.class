package sortingalgorithms;

public class QuickSort {
    static void printArray(int[] arr) {
        for(int i : arr) {
            System.out.print(i + " ");
        }
    }
    static int partitionAlgo(int[] arr, int st, int end) {
        // finding pivotIdx index;
        int pivot = arr[st];
        int count = 0;
        for(int i= st+1; i<=end; i++){
            if(arr[i] <= pivot) {
                count++;
            }
        }
        int pivotIdx = st + count;

        // swapping pivotIdx;
        int temp = arr[st];
        arr[st] = arr[pivotIdx];
        arr[pivotIdx] = temp;
        
        // sorting with respect to pivotIdx element;
        int i = st;
        int j = end;
        while(i < pivotIdx && j > pivotIdx) {
            while (arr[i] <= pivot) i++;
            while(arr[j] > pivot) j--;
            if(i < pivotIdx && j > pivotIdx) {
                int temp2 = arr[i];
                arr[i] = arr[j];
                arr[j] = temp2;
                i++;
                j--;
            }
        }
        return pivotIdx;
    }
    static void quickSort(int[] arr, int st, int end) {
        // base case;
        if(st >= end) return;
        // for pivotIdx index;
        int partitionIdx = partitionAlgo(arr,st,end);
        // recursive call;
        quickSort(arr,st,partitionIdx-1);
        quickSort(arr,partitionIdx+1,end);

    }

    public static void main(String[] args) {
        int[] arr = {7,3,5,4,8,2,9};
        int n = arr.length;
        System.out.println("Array before sorting;");
        printArray(arr);
        System.out.println();
        quickSort(arr,0,n-1);
        System.out.println("Array after sorting;");
        printArray(arr);
    }
}
