package arrays;

// Arrays in Java are like a list of elements of the same type i.e. a list of integers, a list of
//  booleans etc.

public class Arrays {
    public static void main(String[] args) {
        int[] marks = new int[3];
        //int marks[] = new int[3]; // Another way to declare..
        //int[] marks = {97,95,92}; // Another way to declare..
        marks[0] = 97;
        marks[1] = 95;
        marks[2] = 92;

//        System.out.println(marks[0]);
//        System.out.println(marks[1]);
//        System.out.println(marks[2]);

        // for printing all array elements.
        for(int mark : marks){
            System.out.println(mark);
        }

        for(int i=0; i<3; i++){
            System.out.println(marks[i]);
        }
    }
}
