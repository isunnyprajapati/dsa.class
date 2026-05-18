package strings;

import java.util.*;

public class StringIntro {
        public static void main(String[] args) {
                try (Scanner sc = new Scanner(System.in)) {
                }

                // String Declaration;
                String firstName = "Sunny";
                String lastName = "Prajapati";
                // System.out.println(firstName);

                // Input in Strings;
                // System.out.println("Enter name;");
                // String Name = sc.nextLine();
                // System.out.println(Name);

                // Concatenation of Strings;
                // String fullName = firstName + " " + lastName;
                // System.out.println(fullName);

                // Finding length of a string;
                // System.out.println("Length of string : " + fullName.length());

                // Printing individual characters of a string; (CharAt)
                // for(int i=0; i<fullName.length(); i++){
                // System.out.print(fullName.charAt(i) + " ");
                // }

                // String formation;
                // String unkie = "Mukesh";
                // String son = "Rahul";
                // int age = 16;
                // System.out.println(String.format("Hello Mr.%s, How are you. Your son name is
                // %s and he is %d years old. Isn't he;",
                // unkie, son, age )); // System.out.printf(); could be used to format strings;

                // Comparing two Strings;
                // String nam = "Sunny";
                // String nam1 = "Sunny";
                // String name = new String("Hello2");
                // String name1 = new String("Hello");
                // System.out.println(nam == nam1); // Literal method can be compared using
                // equals sign;
                // System.out.println(name.equals(name1)); // Objects cant be compared using
                // equals sign;

                // Finding sub-strings;
                // String sentence = "Hello! ore wa Sunny";
                // String subString = sentence.substring(sentence.length()-5,
                // sentence.length());
                // System.out.println(subString);

                // Strings are immutable. Once declared cant be changed;

                // Checking whether a string is empty ir not;
                // String name = "Sunny";
                // System.out.println(name.isEmpty());
                // String name2 = "";
                // System.out.println(name2.isEmpty());

                // Converting a string from uppercase to lower and lower to upper;
                // String str = "Hello! Ore wa Sunny";
                // System.out.println(str.toLowerCase());
                // System.out.println(str.toUpperCase());

                // Replacing strings or words;
                // String word = "The sky is blue";
                // System.out.println(word.replace("blue", "red"));
                // System.out.println(word);

        }
}
