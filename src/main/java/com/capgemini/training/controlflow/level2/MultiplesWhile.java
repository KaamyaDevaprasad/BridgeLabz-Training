package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Find multiples below 100 using while loop.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class MultiplesWhile {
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

            // Initialize counter to 100
            int counter = limit;

            // Iterate backwards using while loop
            while (counter >= one) {

                // Check if counter is a multiple of number
                if (counter % number == 0) {

                    // Print the multiple
                    System.out.println(counter);

                    // Continue to the next iteration
                    counter--;
                    continue;
                }

                // Decrement counter
                counter--;
            }

        } else {

            // Print if number is invalid
            System.out.println("Please enter a positive integer less than 100");
        }

        // Close the Scanner Stream
        input.close();
    }
}
