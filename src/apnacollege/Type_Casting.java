package apnacollege;

public class Type_Casting {
    public static void main(String[] args) {
        System.out.println("Sunny Prajapati. CS-2K. 1230432658");
        // Widening (Automatic) type casting.
        int num_1 = 12;
        double num_2 = num_1;
        // Narrowing (Manual) type casting.
        double k = 23;
        int l = (int) k;
        System.out.println("Before casting.\nnum_1 = " + num_1 + " and k = " + k);
        System.out.println("After casting.\nnum_2 = " + num_2 + " and l = " + l);
    }
}
