package sortingalgorithms;

public class QuickSortOpt {

    static void swapIdx( int[] arr,int x, int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
    static void printArray(int[] arr){
        for(int s : arr){
            System.out.print(s + " ");
        }
    }

    static void quickSort(int[] arr, int l, int h){
        if(l >= h) return;
        int i = l, j = h;
        int pivot = l;
        while(i < j){
            if((arr[i] > arr[pivot] && arr[j] < arr[pivot])){
                swapIdx(arr,i,j);
                i++; j--;
            }
            if(arr[i] <= arr[pivot]) i++;
            if(arr[j] >= arr[pivot]) j--;
        }
        if(arr[i] < arr[pivot]){
            swapIdx(arr,i,pivot);
            pivot = i;
        }
        if(arr[j] < arr[pivot]){
            swapIdx(arr,j,pivot);
            pivot = j;
        }
        quickSort(arr,l,pivot-1);
        quickSort(arr,pivot+1,h);
    }

    public static void main(String[] args) {
        int[] arr = {0,5,0,3,4,2,9,8,6};
        quickSort(arr,0,arr.length-1);
        printArray(arr);
    }
}