package apnacollege;

public class Temp_Conversion {
    public static void main(String[] args) {
        // Celsius to Fahrenheit.
        double Celsius = 21;
        // conversion to Fahrenheit.
        double Fahrenheit = (Celsius * 1.8) + 32;
        System.out.println("Temp in Fahrenheit = " + Fahrenheit);
        // Fahrenheit to Celsius.
        double fahrenheit = 123;
        double celsius = (fahrenheit - 32) / 1.8;
        System.out.println("Temp in Celsius = " + celsius);
    }
}
