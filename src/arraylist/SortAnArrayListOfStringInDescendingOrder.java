package arraylist;
import java.util.ArrayList;
import java.util.Collections;

public class SortAnArrayListOfStringInDescendingOrder {
    public static void main(String[] args) {
        ArrayList<String> l = new ArrayList<>();
        l.add("Kon'nichiwa");
        l.add("Ore wa");
        l.add("Naamikaze");
        l.add("Sunny");

        System.out.println("OG " + l);
        Collections.sort(l);
        System.out.println("Sorted " + l);
    }
}
