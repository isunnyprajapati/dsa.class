package sortingalgorithms;

/*

Q. Given an array where all its elements are sorted in increasing order except two swapped
elements, sort it in linear time. Assume there are no duplicates in array.

 */
public class Ques01 {
    static void sortSwapped(int[] arr) {
        int n = arr.length;
        int i = 0;
        int j = n-1;

        while(i < j) {
            if(arr[i] < arr[i+1]) i++;
            if(arr[j] > arr[j-1]) j--;
            if(arr[i] > arr[i+1] && arr[j] < arr[j-1]) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
    }
    static void sortSwapped2(int[] arr) {
        int n = arr.length;
        int x = -1, y = -1;

        // corner or edge case;
        if(n <= 1) return;

        // process all adjacent elements;
        for(int i = 1; i < n; i++) {
            if(arr[i-1] > arr[i]) {
                if(x == -1) {
                    x = i-1;
                    y = i;
                } else {
                    y = i;
                }
            }
        }
        
        // swapping values;
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {3,5,9,7,8,6,10};
        sortSwapped(arr);
        for(int i : arr) {
            System.out.print(i + " ");
        }
        sortSwapped2(arr);
        for(int i : arr) {
            System.out.print(i + " ");
        }
    }
}
