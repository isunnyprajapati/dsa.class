package sortingalgorithms;

public class SortingAParticularNumberInArray {
    static void numSort(int[] arr) {
        int n = arr.length;
        for(int i=0; i<n-1; i++) {
            boolean flag = false;
            for(int j = 0; j<n-i-1; j++) {
                if(arr[j] == 0 && arr[j+1] != 0) {
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                    flag = true;
                }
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
        int [] arr = {2,1,0,4,0,6,7};

        numSort(arr);
        printArray(arr);
    }
}
