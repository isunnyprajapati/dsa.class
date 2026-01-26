package strings;

public class ReversingString {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        //For reversing;
        for(int i=0, j=sb.length()-1; i<=sb.length()/2 && j>=sb.length()/2; i++, j--){
            char temp = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(j));
            sb.setCharAt(j, temp);
        }
        System.out.println(sb);
    }
}
