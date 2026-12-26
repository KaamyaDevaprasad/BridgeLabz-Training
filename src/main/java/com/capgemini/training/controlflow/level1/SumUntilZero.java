package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Calculates sum until zero is entered.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class SumUntilZero {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Initialize total to zero
        double total = 0.0;

        // Get the first input value
        double number = input.nextDouble();

        // Run loop until the user enters zero
        while (number != 0) {

            // Add the entered number to total
            total = total + number;

            // Get the next input value
            number = input.nextDouble();
        }

        // Print the final sum
        System.out.println("The total sum is " + total);

        // Close the Scanner Stream
        input.close();
    }
}
