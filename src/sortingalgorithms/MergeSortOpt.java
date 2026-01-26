package sortingalgorithms;

public class MergeSortOpt {

    static void printArray(int[] arr){
        for(int s : arr){
            System.out.print(s + " ");
        }
    }

    static void mergeSort(int[] arr,int l, int h){
        if(l >= h) return ;
        int mid = (l + h)/2;
        mergeSort(arr, l, mid);
        mergeSort(arr, mid+1, h);
        merge(arr, l, mid, h);
    }

    static void merge(int[] arr, int l, int mid, int h){
        int[] temp = new int[arr.length];
        int left = l;
        int right = mid+1;
        int ti = 0;
        while(left <= mid && right <= h){
            if(arr[left] <= arr[right]){
                temp[ti] = arr[left];
                ti++;
                left++;
            } else{
                temp[ti] = arr[right];
                ti++;
                right++;
            }
        }
        while(left <= mid){
            temp[ti] = arr[left];
            ti++;
            left++;
        }
        while(right <= h){
            temp[ti] = arr[right];
            ti++;
            right++;
        }
        for(int i = l; i <= h; i++){
            arr[i] = temp[i-l];
            // Either take new variable for temp starting from zero or i-l(will also start from zero index of temp);
        }
    }

    public static void main(String[] args) {
        int[] arr = {2,4,7,9,8,3,6};
        int n = arr.length;
        mergeSort(arr,0,n-1);
        printArray(arr);
    }
}
