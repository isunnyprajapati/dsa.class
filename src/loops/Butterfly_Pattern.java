package loops;
import java.util.*;

public class Butterfly_Pattern {
    public static void main(String[] args) {
        int m;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number for butterfly dimensions : ");
        m = sc.nextInt();
        int n = m*2;

        for(int i=1; i<=n/2; i++){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            for(int j=1; j<=(n/2)-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=(n/2)-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i=n/2; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            for(int j=1; j<=(n/2)-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=(n/2)-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

}
