package arrays;

public class Insertion_Sorting {
    public static void main(String[] args) {
        int[] arr = {7,4,3,6,8,9};
        //Insertion sorting;
        for(int i=0; i<arr.length; i++){
            int current = arr[i];
            int j = i-1;
            while(j >= 0 && current < arr[j]) {
                arr[j+i] = arr[j];
                j--;
            }
            //placement;
            arr[j+1] = current;
        }
        //printing array;
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
