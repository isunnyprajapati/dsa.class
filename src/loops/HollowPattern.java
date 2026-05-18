package loops;

import java.util.*;

/*  * * * * * i=1; j=1,2,3,4,5;
    *       * i=2; j=5;
    *       * i=3; j=5;
    *       * i=4; j=5;
    *       * i=5; j=5;
    * * * * * i=6; j=1,2,3,4,5;
*/
public class HollowPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r, c;
        System.out.print("Enter no of rows : ");
        r = sc.nextInt();
        System.out.print("Enter no of columns : ");
        c = sc.nextInt();

        // Outer Loop
        for (int i = 1; i <= r; i++) {

            // Inner Loop
            for (int j = 1; j <= c; j++) {
                if (i == 1 || i == r || j == 1 || j == c) {
                    System.out.print("*  ");

                } else {
                    System.out.print("   ");
                }
            }

            System.out.println();
        }
        sc.close();
    }
}
