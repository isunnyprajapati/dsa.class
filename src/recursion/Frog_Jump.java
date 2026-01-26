package recursion;

public class Frog_Jump {

    static int minCost(int[] arr, int i) {
        if(i == arr.length-1) return 0;
        int op1 = Math.abs(arr[i+1] - arr[i]);
         if(i == arr.length-2) return op1;
         int op2 = Math.abs(arr[i+2] - arr[i]);
         if(op1 < op2) {
             return op1 + minCost(arr,i+1);
         } else {
             return op2 + minCost(arr,i+2);
         }

        /* Another way;

        if(i == arr.length-1) return 0;
        int op1 = Math.abs(arr[i+1] - arr[i]) + minCost(arr,i+1);
        if(i == arr.length-2) return op1;
        int op2 = Math.abs(arr[i+2] - arr[i]) + minCost(arr,i+2);
        return Math.min(op1,op2);

         */
    }

    public static void main(String[] args) {
        int[] h = {10,30,40,20};

        System.out.println(minCost(h,0));
    }
}
