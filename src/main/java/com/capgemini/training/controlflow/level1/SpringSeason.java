package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Checks Spring Season.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class SpringSeason {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get month and day from command line arguments
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Define the starting and ending dates
        int startMonth = 3;
        int startDay = 20;
        int endMonth = 6;
        int endDay = 20;

        // Check whether the given date falls in Spring Season
        if ((month == startMonth && day >= startDay) ||
                (month > startMonth && month < endMonth) ||
                (month == endMonth && day <= endDay)) {

            // Print Spring Season
            System.out.println("Its a Spring Season");

        } else {

            // Print not Spring Season
            System.out.println("Not a Spring Season");
        }

        // Close the Scanner Stream
        input.close();
    }
}
