package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Compares natural number sum calculations.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class NaturalSumWhile {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        int number = input.nextInt();

        // Define fixed values
        int one = 1;
        int two = 2;

        // Check if the number is a natural number
        if (number > 0) {

            // Calculate sum using formula
            int formulaSum = number * (number + one) / two;

            // Initialize variables for while loop calculation
            int counter = one;
            int whileSum = 0;

            // Calculate sum using while loop
            while (counter <= number) {

                // Add current counter to sum
                whileSum = whileSum + counter;

                // Increment counter
                counter++;
            }

            // Print both calculated sums
            System.out.println("Sum using formula = " + formulaSum);
            System.out.println("Sum using while loop = " + whileSum);

            // Compare both results
            boolean areEqual = (formulaSum == whileSum);

            // Print comparison result
            System.out.println("Are both results equal? " + areEqual);

        } else {

            // Print if number is not natural
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        // Close the Scanner Stream
        input.close();
    }
}