package arrays;
import java.util.*;

public class Search_for_a_Number_in_2D_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of rows;");
        int rows = sc.nextInt();
        System.out.println("enter the no of columns;");
        int columns = sc.nextInt();
        int[][] numbers = new int[rows][columns];

        // for input;
        System.out.println("Enter numbers or elements of a 2D array;");
        for(int i=0; i<numbers.length; i++){
            for(int j=0; j<numbers[i].length; j++){
                numbers[i][j] = sc.nextInt();
            }
        }
        // for x;
        System.out.println("Which number do you want to search;");
        int x = sc.nextInt();

        boolean notFound = true;
        // for search
        for(int i=0; i<numbers.length; i++){
            for(int j=0; j<numbers[i].length; j++){
                if(numbers[i][j]==x){
                    System.out.println(x+" found at "+(i+1)+"th row and "+(j+1)+"th column;");
                    notFound = false;
                    break;
                }
            }
        }
        if(notFound){
            System.out.println(x+" not found :(");
        } else {
            System.out.println("Yay! Found it :)");
        }
    }

}
