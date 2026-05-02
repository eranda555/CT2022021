package Q5;

import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        // Conversion
        double celsius = (5.0 / 9) * (fahrenheit - 32);

        // Output
        System.out.println("Temperature in Celsius: " + celsius);

        sc.close();
    }
}