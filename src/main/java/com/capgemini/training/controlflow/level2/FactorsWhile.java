package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Finds factors using while loop.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class FactorsWhile {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        int number = input.nextInt();

        // Initialize counter
        int counter = 1;

        // Check if the number is a positive integer
        if (number > 0) {

            // Iterate using while loop
            while (counter < number) {

                // Check if counter is a factor of number
                if (number % counter == 0) {

                    // Print the factor
                    System.out.println(counter);
                }

                // Increment counter
                counter++;
            }

        } else {

            // Print if number is not positive
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner Stream
        input.close();
    }
}