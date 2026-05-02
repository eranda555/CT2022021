package Q6;

import java.util.Scanner;
import java.time.Year;

public class Q6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter your birth year: ");
        int birthYear = sc.nextInt();

        // Get current year automatically
        int currentYear = Year.now().getValue();

        // Calculate age
        int age = currentYear - birthYear;

        // Output
        System.out.println("You were born in " + birthYear +
                " and will be (are) " + age + " this year.");

        sc.close();
    }
}