package QsPractice;
import java.util.*;
/*       1
        2 2
       3 3 3
      4 4 4 4
     5 5 5 5 5
 */
public class A_Number_Pyramid {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number for its pyramid : ");
        n = sc.nextInt();
        //int r = (n*2)-1;

        for(int i=1; i<=n; i++){
             for(int j=1; j<=n-i; j++){
                 System.out.print(" ");
             }

             for(int j=1; j<=i; j++){
                 System.out.print(i+" ");
             }
            System.out.println();
        }














//        if(n%2!=0){
//            for(int i=1; i<=n; i++){
//                for(int j=1; j<=(n/2+1)-i; j++){
//                    System.out.print("  ");
//                }
//                for(int j=1; j<=i; j++){
//                    System.out.print(i+" ");
//                }
//                System.out.println();
//            }
//        } else {
//            for(int i=1; i<=n; i++){
//                for(int j=1; j<=(n/2)-i; j++){
//                    System.out.print("  ");
//                }
//                for(int j=1; j<=i; j++){
//                    System.out.print(i+" ");
//                }
//                System.out.println();
//            }
//       }
    }

}
