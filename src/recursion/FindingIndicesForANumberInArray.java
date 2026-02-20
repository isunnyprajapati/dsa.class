package recursion;

public class FindingIndicesForANumberInArray {

    static void findIndices(int[] arr, int i, int n) {
        if(i == arr.length) return;
        if(arr[i] == n) {
            System.out.print(i + " ");
        }
        findIndices(arr,++i,n);
    }

    public static void main(String[] args) {
        int[] arr = {2,3,5,5,6,9};

        findIndices(arr, 0,5);
    }
}
