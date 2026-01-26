package sortingalgorithms;

public class SortingStrings {

    static void sortStrings(String[] str) {
        int n = str.length;
        // comparing strings;
        for(int i = 0; i<n-1; i++) {
            int min_idx = i;
            for(int j = i+1; j<n; j++) {
                if(str[min_idx].compareTo(str[j]) > 0) {
                    min_idx = j;
                }
            }
            // swapping str[min_idx], str[i];
            String temp = str[min_idx];
            str[min_idx] = str[i];
            str[i] = temp;
        }
    }

    public static void main(String[] args) {
        String[] fruits = {"grapes", "papaya", "banana","guava","watermelon"};

        sortStrings(fruits);
        for(String i : fruits) {
            System.out.print(i + " ");
        }
    }
}
