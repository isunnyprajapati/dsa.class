package queses;

public class RecursionEasyQueses {

    static float meanOfArray(int[] arr, int i){
        if(i == arr.length-1) {
            return arr[i];
        } else {
            return (arr[i] + (meanOfArray(arr,i+1)*(arr.length-i-1))) / (arr.length - i);
        }
    }

    static String reverseString(String str, int n){
        if(n == 0) return " ";
        return str.charAt(n-1) + reverseString(str,n-1);
    }

    static int lenOfString(String str){
        if(str.isEmpty()){
            return 0;
        } else {
            return 1 + lenOfString(str.substring(1));
        }
    }

    static int sumOfDigits(int num){
        if(num == 0) return 0;
        return (num % 10) + sumOfDigits(num/10);
    }

    static int sumOfArrayElements(int[] arr, int i){
        if(i == arr.length) return 0;
        return arr[i] + sumOfArrayElements(arr,i+1);
    }

    static void fibonacci(int n){
        for(int i =0; i < n; i++){
            System.out.print(fibonacciMain(i) + " ");
        }
    }

    static void fibonacciReverse(int n){
        for(int i = n; i >= 0; i--){
            System.out.print(fibonacciMain(i) + " ");
        }
    }

    static int fibonacciMain(int n){
        if(n == 0){
            return 0;
        }
        if(n == 1) {
            return 1;
        }
        return fibonacciMain(n-1) + fibonacciMain(n-2);
    }

    static int minOfArray(int[] arr, int i){
        if(i == arr.length-1) return arr[i];
        int min = minOfArray(arr,i+1);
        if(arr[i] < min) {
            return arr[i];
        } else {
            return min;
        }
    }

    static int maxOfArray(int[] arr, int i){
        if(i == arr.length-1) return arr[i];
        int max = maxOfArray(arr,i+1);
        if(arr[i] > max) {
            return arr[i];
        } else {
            return max;
        }
    }

    static boolean isPalindrome(String str){
        if(str.length() == 1 || str.isEmpty()) return true;
        if(str.charAt(0) == str.charAt(str.length()-1)) {
            return isPalindrome(str.substring(1,str.length()-1));
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        int[] arr = {3,9,7,-1,-4,0,2,5,33,5,};
//        System.out.println(meanOfArray(arr,0));
        String str = "Sunny";
//        System.out.println(reverseString(str,str.length()));
//        System.out.println(lenOfString(str));
//        System.out.println(sumOfDigits(123));
//        System.out.println(sumOfArrayElements(arr,0));
//        System.out.println("Min is: " + minOfArray(arr,0));
//        System.out.println("Max is: " + maxOfArray(arr,0));
//        System.out.println(isPalindrome(""));
//        fibonacci(8);
//        fibonacciReverse(8);
    }
}
