package arraylist;
import java.util.ArrayList;
import java.util.Collections;


public class ReverseAnArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0);
        list.add(10);
        list.add(3);
        list.add(5);
        list.add(22);
        list.add(10);
        System.out.println("Original list "+list);

        // Reversing by loops;
//        for(int i=0 , j=list.size()-1; i<=list.size()/2 && j>=list.size()/2; i++, j--){
//            Integer temp = Integer.valueOf(list.get(i));
//            list.set(i, list.get(j));
//            list.set(j, temp);
//        }

        // Reversing by collections class;
        Collections.reverse(list);

        System.out.println("Reversed list "+list);

        // Sorting by collections class; // In ascending order;
        Collections.sort(list);
        System.out.println("Sorted list (In ascending order) "+list);

        // Sorting by collections class; // In descending order;
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("Sorted list (In descending order) "+list);
    }
}
