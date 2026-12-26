package com.capgemini.training.controlflow.level3;
import java.util.Scanner;
/**
 * Checks if a given year is a leap year using a single if condition.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class LeapYearSingleIf {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for year
        System.out.print("Enter a year (>= 1582): ");
        int year = input.nextInt();

        // Check Gregorian calendar limit and leap year rules in a single if statement
        if (year >= 1582 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year (or is before 1582)");
        }

        // Closing the Scanner Stream
        input.close();
    }
}
