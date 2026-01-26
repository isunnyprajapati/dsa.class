package arraylist;
import java.util.ArrayList;

// All methods and classes uses and info about it;

public class MyArrayList {
    public static void main(String[] args) {
        //Wrapper classes
//        Integer i = Integer.valueOf(4);
//        System.out.println(i);
//        Float f = Float.valueOf(4.5f);
//        System.out.println(f);

        ArrayList<Integer> l1 = new ArrayList<>();

        // Add new elements;
        l1.add(3);
        l1.add(4);
        l1.add(5);
        l1.add(6);

        // Get an elements at index i;

//        System.out.println(l1.get(2)); // output 5;

        // Print by loop;
//        for(int i=0; i<l1.size(); i++){
//            System.out.println(l1.get(i)); // output 3,4,5,6

        // Printing the arraylist directly;
        System.out.println(l1);

        // Adding elements at index i;
        l1.add(1,7);
        System.out.println(l1);

        // Modifying element at index i;
        l1.set(1, 10);
        System.out.println(l1);

        // Removing element at index i;
        l1.remove(1);
        System.out.println(l1);

        // Removing an element e;
        l1.remove(Integer.valueOf(5));
        System.out.println(l1);

        // Checking if an element exist;
        boolean ans = l1.contains(Integer.valueOf(4));  // only 4 would be valid too;
        System.out.println(ans);
        // If you don't specify class, you can put anything inside it;
        ArrayList l = new ArrayList();
        l.add("Hello");
        l.add(6);
        l.add(2.5);
        l.add(true);
        System.out.println(l);

    }
}
