package strings;

public class StringBuilderIntro {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println(sb);

        //Char of index i;
        System.out.println(sb.charAt(0));

        //Set char at index i;
        sb.setCharAt(0, 'L');
        System.out.println(sb);

        //Inserting a character;
        sb.insert(2, 'u');
        System.out.println(sb);

        //Delete the extra char 'u';
        sb.delete(2,3);
        System.out.println(sb);

        //Adding chars at end; // appending;
        sb.append('p');
        System.out.println(sb);
    }
}
