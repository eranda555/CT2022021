package Q7;

import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter weight (kg): ");
        int w = sc.nextInt();

        System.out.print("Enter height (cm): ");
        int h = sc.nextInt();

        // Calculation
        double bmi = w / Math.pow(h / 100.0, 2);

        // Output
        System.out.println("Your BMI is: " + bmi);

        sc.close();
    }
}