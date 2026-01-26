package binarydecimalnumber;

public class bits {
    public static void main(String[] args) {
        int n = 5; //0101
        int pos = 2;
        int bitMask = 1<<pos;

//        if((bitMask & n) == 0) {
//            System.out.println("Bit was 0");
//        } else {
//            System.out.println("Bit was 1");
//        }

        //Set in bit;
//        int bitSet = bitMask | n;
//        System.out.println(bitSet);


        //Clear bit;
        int clear = ~bitMask;
        int bitSet = clear & n;

        System.out.println(bitSet);
    }
}
