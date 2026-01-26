package queses;

public class Recursion_Medium_Ques {
    static void print2DArray(int[][] arr){
        for (int[] ints : arr) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();
        }
    }
    //Failed!!!!! Out of limit for now!!!!!
    static void floodFill(int[][] arr, int i, int j){
        if(arr[i][j] == arr[i][j+1]){
            arr[i][j] = 3;
            arr[i][j+1] = 3;
        }
    }

    public static void main(String[] args) {
        int[][] arr = {{1,1,1},{1,1,0},{1,0,1}};
        floodFill(arr,0,0);
    }
}
