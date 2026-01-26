package queses;


class TestRun3 {
    static void insertionSort(int[] arr) {
        for(int i = 0; i < arr.length; i++){
            int min = i;
            for(int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) min = j;
            }
            //swapping
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }
    public static void main(String[] args) {
        int[] arr = {2,4,1,5,8,9,4,2};
        insertionSort(arr);
        for(int i : arr) System.out.print(i + " ");
//        System.out.println("Am i realy gonna be okay?");
//        System.out.println("Seems so maybe");
    }
}
