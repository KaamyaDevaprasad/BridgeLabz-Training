package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Finds multiples below 100.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class MultiplesFor {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        int number = input.nextInt();

        // Define fixed values
        int limit = 100;
        int one = 1;

        // Check if number is positive and less than 100
        if (number > 0 && number < limit) {

            // Iterate backwards from 100 to 1
            for (int counter = limit; counter >= one; counter--) {

                // Check if counter is a multiple of number
                if (counter % number == 0) {

                    // Print the multiple
                    System.out.println(counter);

                    // Continue to the next iteration
                    continue;
                }
            }

        } else {

            // Print if number is invalid
            System.out.println("Please enter a positive integer less than 100");
        }

        // Close the Scanner Stream
        input.close();
    }
}
