package arrays;

public class Bubble_Sorting_in_Array {
    public static void main(String[] args) {
        int[] arr = {7,5,3,4,6,8};

        // Bubble sorting;
        for(int i=0; i<arr.length-1; i++){
            for(int j = 0; j< arr.length-i-1; j++){
                if(arr[j] > arr[j+1]) {
                    //swap;
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        //Printing array;
        for(int i=0; i<arr.length-1; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
