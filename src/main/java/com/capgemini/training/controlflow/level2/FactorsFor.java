package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Finds factors using for loop.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class FactorsFor {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        int number = input.nextInt();

        // Define starting value
        int one = 1;

        // Check if the number is a positive integer
        if (number > 0) {

            // Iterate from 1 to number
            for (int counter = one; counter < number; counter++) {

                // Check if counter is a factor of number
                if (number % counter == 0) {

                    // Print the factor
                    System.out.println(counter);
                }
            }

        } else {

            // Print if number is not positive
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner Stream
        input.close();
    }
}
