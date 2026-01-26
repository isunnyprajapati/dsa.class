package queses;


public class ArrayQueses {

    static void printArray(int[] arr){
        for(int i : arr){
            System.out.print(i + " ");
        }
    }
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        int count = 0;
        for(int i=0; i<n-1; i++) {
            boolean flag = false;
            for(int j = 1; j<n-i; j++) {
                if(arr[j-1] > arr[j]) {
                    int temp = arr[j-1];
                    arr[j-1] = arr[j];
                    arr[j] = temp;
                    flag = true;
                }
                count++;
            }
            if(!flag) {
                return;
            }
        }
    }

    static void zero(int[] arr){
        int count = 0, count2 = 0;
        for(int j = 0; j < arr.length; j++) {
            boolean flag = false;
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i] == 0 && arr[i + 1] != 0) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    flag = true;
                }
                count++;
            }
            count2++;
            if(!flag) {
                break;
            }
        }
        printArray(arr);
        System.out.println("\n" + count2 +" "+count);
    }

    static void sortString(String[] list){
        for(int i = 0; i < list.length; i++){
            for(int j =0; j < list.length-1; j++){
                if(list[j].compareTo(list[j+1]) > 0){
                    String temp = list[j];
                    list[j] = list[j+1];
                    list[j+1] = temp;
                }
            }
        }
        for(String i : list){
            System.out.print(i + " ");
        }
    }

    static void peakElement(int[] arr) {
        for (int i = 1; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1] && arr[i] > arr[i - 1]) {
                System.out.println("Peak element is " + arr[i]);
            }
        }
    }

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
        System.out.println(count + " iterations");
    }

    static int[] rotateArray(int[] arr,int r){
        if(r >= arr.length) r = r % arr.length;
        int[] ans = new int[arr.length];
        int k = 0;
        for(int i = arr.length-r; i < arr.length; i++){
            ans[k++] = arr[i];
        }
        for(int i = 0; i <= r; i++){
            ans[k++] = arr[i];
        }
        return ans;
    }

    static void findMissingNumber(int[] arr){
        bubbleSort(arr);
        for(int i = 1; i < arr.length; i++){
            if(arr[i-1] != i){
                System.out.println(i + " is the missing number;");
                return;
            }
        }
    }

//    static void unionAndIntersection(int[] arr, int[] arr2){
//        Arraylist union = new Arraylist();
//        Arraylist intersect = new Arraylist();
//        //Union part;
//        for(int i = 0; i < arr.length; i++){
//            boolean flag = false;
//            for(int j = 0; j < union.; j++){
//                if(arr[i] == union[j]) flag = true;
//            }
//            if(!flag) union[k++] = arr[i];
//            count++;
//        }
//
//
//    }

    static void union(int[] arr, int[] arr2){
        int n1, n2, count = 0;
        if(arr.length < arr2.length) {
            n1 = arr.length; n2 = arr2.length;
        } else {
            n1 = arr2.length;
            n2 = arr.length;
        }
        int k = 0;
        int[] union = new int[n1 + n2+1];
        //Union part;
        for(int i = 0; i < arr.length; i++){
            boolean flag = false;
            for(int j = 0; j < union.length; j++){
                if(arr[i] == union[j]) flag = true;
            }
            if(!flag) union[k++] = arr[i];
            count++;
        }
        for(int i = 0; i < arr2.length; i++){
            boolean flag = false;
            for(int j = 0; j <= k; j++){
                if(arr2[i] == union[j]) {
                    flag = true;
                }
                count++;
            }
            if(!flag){
                union[k++] = arr2[i];
            }
        }
        int inc = 0;
        for(int i = 0; i < union.length; i++){
            if(union[i] != 0){
                inc++;
            }
            count++;
        }
        int[] union2 = new int[inc];
        for(int i = 0; i < union2.length; i++){
            union2[i] = union[i];
            count++;
        }
        //printing union;
        System.out.print("Union is: ");
        printArray(union2);
        System.out.println("\n" + count);
    }

    static void intersection(int[] arr, int[] arr2){
        // Note-->!!!!!!!!
        // There is a better way to sort this problem in 'Sorting_Algo_Ques' file;

        int n1, n2, count = 0;
        if(arr.length < arr2.length) {
            n1 = arr.length; n2 = arr2.length;
        } else {
            n1 = arr2.length;
            n2 = arr.length;
        }
        int k = 0;
        int[] intersect = new int[n1];
        //intersection part;
        int l = 0;
        int f = 0;
        for(int i = 0; i < arr.length; i++){
            boolean isthere = false;
            for(int j = 0; j < arr2.length; j++){
                if(arr[i] == arr2[j]) {
                    for(int p = 0; p < intersect.length; p++){
                        if(arr[i] == intersect[p]){
                            isthere = true;
                        }
                    }
                    f++;
                }
                count++;
            }
            if(!isthere && f > 0) intersect[l++] = arr[i];
        }
        int inc2 = 0;
        for(int i = 0; i < intersect.length; i++){
            if(intersect[i] != 0){
                inc2++;
            }
            count++;
        }
        int[] intersect2 = new int[inc2];
        for(int i = 0; i < intersect2.length; i++){
            intersect2[i] = intersect[i];
            count++;
        }
        //printing intersection;
        System.out.print("Intersection is: ");
        printArray(intersect2);
        System.out.println("\n" + count);
    }

    public static void main(String[] args) {
        int[] arr = {12, 54, 34, 65, 78, 76, 56};
//        peakElement(arr);
//        printArray(arr);
        int[] arr2 = {1, 2, 1, 0, 0, 2, 0, 1, 0, 1};
//        sortZeroOneTwo(arr2);
//        printArray(arr2);
        int[] arr3 = {1,2,3,4,5};
//        arr3 = rotateArray(arr3,2);
//        printArray(arr3);
        int[] arr4 = {1, 2, 4, 6, 3, 7, 8};
//        findMissingNumber(arr4);
        int[] arr5 = {2,3,3,1};
        int[] arr6 = {1,3};
//        unionAndIntersection(arr5,arr6);
//        union(arr5,arr6);
//        intersection(arr5,arr6);
//        zero(arr2);
    }
}