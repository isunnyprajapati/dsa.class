package arrays;

public class Selection_Sorting {
    public static void main(String[] args) {
        int[] arr = {7,4,3,6,8,9};

        //Selection sorting;
        for(int i=0; i<arr.length-1; i++){
            int smallest = i;
            for(int j = i+1; j<arr.length; j++){
                if(arr[smallest] > arr[j]) {
                    smallest = j;
                }
            }
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
        }
        //Printing array;
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
