package com.capgemini.training.controlflow.level3;
import java.util.Scanner;
/**
 * Checks if a given year is a leap year using multiple if-else statements.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class LeapYear {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for year
        System.out.print("Enter a year (>= 1582): ");
        int year = input.nextInt();

        // Check if the year corresponds to the Gregorian calendar
        if (year >= 1582) {
            // Check divisibility by 4, 100, and 400 using multiple if-else statements
            if (year % 4 == 0) {
                if (year % 100 == 0) {
                    if (year % 400 == 0) {
                        System.out.println(year + " is a Leap Year");
                    } else {
                        System.out.println(year + " is not a Leap Year");
                    }
                } else {
                    System.out.println(year + " is a Leap Year");
                }
            } else {
                System.out.println(year + " is not a Leap Year");
            }
        } else {
            System.out.println("Invalid input. The LeapYear program only works for year >= 1582.");
        }

        // Closing the Scanner Stream
        input.close();
    }
}
