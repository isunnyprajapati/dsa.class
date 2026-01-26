package sortingalgorithms;

// This algorithm is good for sort integer range;
public class CountSort {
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
    static void basicCountSort(int[] arr) {
        int n = arr.length;
        int max = findMax(arr);
        int[] count = new int[max + 1];
        for (int i = 0; i < n; i++) {
            count[arr[i]]++;
        }
        int k = 0;
        for(int i = 0; i < max + 1; i++){
            if(count[i] > 0) {
                for(int j = 0; j < count[i]; j++) {
                    arr[k++] = i;
                }
            }
        }
    }
    static void countSort(int[] arr) {
        int n = arr.length;
        int max = findMax(arr);
        int[] count = new int[max + 1];
        int[] output = new int[n];
        for (int i = 0; i < n; i++) { // frequency array;
            count[arr[i]]++;
        }
        // prefix sum array;
        prefixSum(count);

        //Find the index of each element int the original array and put it in output array;
        for(int i=n-1; i>=0; i--) {
            int idx = count[arr[i]] - 1;
            output[idx] = arr[i];
            count[arr[i]]--;
        }

        // Copying output array's elements int original array;
        for(int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    public static void main(String[] args) {
        int[] arr = {5,4,3,7,5,8,3,1};

//        basicCountSort(arr,arr.length);
        countSort(arr);
        printArray(arr);
    }
}
