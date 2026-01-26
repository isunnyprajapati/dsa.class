package arrays;
import java.util.Arrays;

public class Deep_Copy_or_Cloning_Of_Array {

    public static void printArray(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6};

        int[] arr2 = arr;

        printArray(arr);
        printArray(arr2);
//        arr2[0]=0;
//        arr2[1]=0;

        // It changes the main values coz it stores the memory locations of values;

        printArray(arr);
        printArray(arr2);

        // To make a clone for arr2;

        arr2 = arr.clone();
        arr2[0]=0;
        arr2[1]=0;
        printArray(arr);
        printArray(arr2);

        // Another way to make a clone by Arrays.copyOf(arrayName, length);
        // It can copy from ranges-->> Arrays.copyOf(arr, 1,4); --> means 1 to 4;
        arr2 = Arrays.copyOf(arr,arr.length);
        arr2[0] = 11;
        arr2[1] = 22;
        printArray(arr);
        printArray(arr2);

    }
}
