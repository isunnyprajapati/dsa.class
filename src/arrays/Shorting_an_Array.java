package arrays;

public class Shorting_an_Array {
    public static void main(String[] args) {
        int[] arr = {2,3,5,1,6,7};

        int small = arr[0];
        int big = arr[0];

        for(int i=0; i<arr.length; i++){
            if(small>arr[i]) {
                small=arr[i];
            }
            if(big<arr[i]){
                big=arr[i];
            }
        }
        int[] arr2 = new int[arr.length];
        int k=0;
        boolean yes=false;
        for(int i=0,l=0; i<big && l<arr.length; i++,l++){
            for(int j=0; j<arr.length; j++){
                if(k==arr[j]){
                    arr2[l]=k;
                }
            }
            k++;
        }

        for(int i=0; i<arr2.length; i++){
            System.out.println(arr2[i]);
        }
    }
}
