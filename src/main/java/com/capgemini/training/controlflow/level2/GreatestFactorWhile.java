package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Finds greatest factor using while loop.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class GreatestFactorWhile {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        int number = input.nextInt();

        // Initialize greatest factor
        int greatestFactor = 1;

        // Check if the number is a positive integer
        if (number > 0) {

            // Initialize counter to number - 1
            int counter = number - 1;

            // Iterate backwards using while loop
            while (counter >= 1) {

                // Check if counter is a factor of number
                if (number % counter == 0) {

                    // Assign counter to greatest factor
                    greatestFactor = counter;

                    // Exit the loop
                    break;
                }

                // Decrement counter
                counter--;
            }

            // Print the greatest factor
            System.out.println("The greatest factor of " + number
                    + " beside itself is " + greatestFactor);

        } else {

            // Print if number is not positive
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner Stream
        input.close();
    }
}
