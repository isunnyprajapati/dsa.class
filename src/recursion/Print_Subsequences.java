package recursion;

public class Print_Subsequences {

    static void printSSQ(String str, String currAns) {
         if(str.isEmpty()) {
             System.out.println(currAns);
             return;
         }
         char curr = str.charAt(0);
         String remString = str.substring(1);
         printSSQ(remString, currAns + curr);
         printSSQ(remString, currAns);

    }

    public static void main(String[] args) {
        printSSQ("abs", "");
    }
}
