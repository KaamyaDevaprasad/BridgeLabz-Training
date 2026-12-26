package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Calculates sum until non-positive number.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class SumUntilNegative {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Initialize total to zero
        double total = 0.0;

        // Run an infinite while loop
        while (true) {

            // Get input value from the user
            double number = input.nextDouble();

            // Check if number is zero or negative
            if (number <= 0) {

                // Exit the loop
                break;
            }

            // Add the number to total
            total = total + number;
        }

        // Print the final sum
        System.out.println("The total sum is " + total);

        // Close the Scanner Stream
        input.close();
    }
}
