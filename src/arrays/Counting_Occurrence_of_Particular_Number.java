package arrays;

public class Counting_Occurrence_of_Particular_Number {
    public static void main(String[] args) {
        int[] arr = {2,5,3,5,4,5,6};
        int count=0;
        int lastIndex = -1;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==5){
                count++;
                //For last index at which 5 found;
                lastIndex = i;
            }
        }
        System.out.println("5 occurred in array "+count+" times");
        System.out.println("last index for the occurrence of 5 is "+lastIndex);
    }
}
