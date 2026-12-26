package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Calculates power using while loop.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class PowerWhile {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input values for number and power
        int number = input.nextInt();
        int power = input.nextInt();

        // Initialize result and counter
        long result = 1;
        int counter = 0;

        // Check if number and power are non-negative integers
        if (number >= 0 && power >= 0) {

            // Calculate power using while loop
            while (counter < power) {

                // Multiply result by number
                result = result * number;

                // Increment counter
                counter++;
            }

            // Print the calculated power
            System.out.println(number + " raised to power "
                    + power + " is " + result);

        } else {

            // Print if inputs are invalid
            System.out.println("Please enter non-negative integers");
        }

        // Close the Scanner Stream
        input.close();
    }
}
