package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Calculates factorial using for loop.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class FactorialFor {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        int number = input.nextInt();

        // Initialize factorial
        long factorial = 1;

        // Check if number is a non-negative integer
        if (number >= 0) {

            // Calculate factorial using for loop
            for (int counter = 1; counter <= number; counter++) {

                // Multiply counter with factorial
                factorial = factorial * counter;
            }

            // Print the factorial
            System.out.println("The factorial of " + number
                    + " is " + factorial);

        } else {

            // Print if number is negative
            System.out.println("Factorial is not defined for negative numbers");
        }

        // Close the Scanner Stream
        input.close();
    }
}
