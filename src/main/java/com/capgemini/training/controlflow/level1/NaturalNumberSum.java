package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Finds the sum of natural numbers.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class NaturalNumberSum {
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

            // Calculate the sum using the formula
            int sum = number * (number + one) / two;

            // Print the result
            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);

        } else {

            // Print if the number is not natural
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        // Close the Scanner Stream
        input.close();
    }
}
