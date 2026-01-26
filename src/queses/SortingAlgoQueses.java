package queses;

public class SortingAlgoQueses {
    static void printArray(int[] arr) {
        for(int i : arr) {
            System.out.print(i + " ");
        }
    }
    static void swapIdx( int[] arr,int x, int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    static void sortTwoElement(int[] arr){
        if(arr.length == 0) System.out.println("Empty array!");
        int i = 0, j = arr.length-1;
        while(i < j){
            if(arr[i] <= arr[i+1]) {
                i++;
            }
            if(arr[j] >= arr[j-1]){
                j--;
            }
            if(arr[i] > arr[i+1] && arr[j] < arr[j-1]){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                return;
            }
        }
    }

    static void sortPositiveNegative(int[] arr){
        if(arr.length == 0) System.out.println("Empty array!");
        int i = 0, j = arr.length-1;
        while(i < j){
            if(arr[i] < 0) {
                i++;
            }
            if(arr[j] >= 0){
                j--;
            }
            if(arr[i] > 0 && arr[j] < 0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
    }

    static void sortZeroOneTwo(int[] arr){
        if(arr.length == 0) System.out.println("Empty array!");
        int i = 0, j = arr.length-1;
        int l = 0, h = arr.length-1;
        int count = 0;
        while(i < j){
            count++;
            if(arr[i] == 0){
                swapIdx(arr,i,l);
                l++;
            }
            if(arr[j] == 0){
                swapIdx(arr,j,l);
                l++;
            }
            if(arr[i] == 2){
                swapIdx(arr,i,h);
                h--;
            }
            if(arr[j] == 2){
                swapIdx(arr,j,h);
                h--;
            }
            i++; j--;
        }
        System.out.println(count + " iterations.");
    }


    public static void main(String[] args) {
        int[] arr = {10,5,6,7,8,9,3};
        int[] arr2 = {1,-2,4,-4,-6,0,-9,8,7};
        int[] arr3 = {1,1,0,2,0,2,1,0};
//        sortTwoElement(arr);
//        printArray(arr);
//        sortPositiveNegative(arr2);
//        printArray(arr2);
        sortZeroOneTwo(arr3);
        printArray(arr3);
    }
}
