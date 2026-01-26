package sortingalgorithms;

public class RadixSort {
    static void prefixSum(int[] arr) {
        int n = arr.length;
        for(int i = 1; i<n; i++) {
            arr[i] = arr[i-1] + arr[i];
        }
    }
    static void printArray(int[] arr) {
        for(int i : arr) {
            System.out.print(i + " ");
        }
    }
    static int findMax(int[] arr) {
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length-1; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    static void countSort(int[] arr,int place) {
        int n = arr.length;
        int[] count = new int[10];
        int[] output = new int[n];
        for (int i = 0; i < n; i++) { // frequency array;
            count[(arr[i]/place)%10]++;
        }
        // prefix sum array;
        prefixSum(count);

        //Find the index of each element int the original array and put it in output array;
        for(int i=n-1; i>=0; i--) {
            int idx = count[(arr[i]/place)%10] - 1;
            output[idx] = arr[i];
            count[(arr[i]/place)%10]--;
        }

        // Copying output array's elements int original array;
        for(int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }
    static void radixSort(int[] arr) {
        int max = findMax(arr);
        for(int place = 1; max/place > 0; place *= 10){
            countSort(arr,place);
        }
    }


    public static void main(String[] args) {
        int[] arr = {290,365,343,765,876,322};

        radixSort(arr);
        printArray(arr);
    }
}
