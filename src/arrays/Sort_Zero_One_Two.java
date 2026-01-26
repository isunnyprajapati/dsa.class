package arrays;

public class Sort_Zero_One_Two {

    static void sortZeroOneTwo(int[] arr) {
        int k = 0, count = 0;
        for (int i = k; i < arr.length; i++) {
            if (arr[i] == 0) {
                int temp = arr[k];
                arr[k] = arr[i];
                arr[i] = temp;
                k++;
            }
            count++;
        }
        for (int i = k; i < arr.length; i++) {
            if (arr[i] == 1) {
                int temp = arr[k];
                arr[k] = arr[i];
                arr[i] = temp;
                k++;
            }
            count++;
        }
        for (int i = k; i < arr.length; i++) {
            if (arr[i] == 2) {
                int temp = arr[k];
                arr[k] = arr[i];
                arr[i] = temp;
                k++;
            }
            count++;
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
        int[] arr2 = {1, 2, 1, 0, 0, 2, 0, 1, 0, 1};
        sortZeroOneTwo(arr2);
        for(int i : arr2){
            System.out.print(i + " ");
        }
    }
}
