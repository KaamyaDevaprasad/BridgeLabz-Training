package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Checks whether a number is divisible by 5.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class DivisibilityChecker {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        int number = input.nextInt();

        // Define the divisor
        int divisor = 5;

        // Check if the number is divisible by 5
        boolean isDivisible = (number % divisor == 0);

        // Print the result
        System.out.println("Is the number " + number +
                " divisible by 5? " + isDivisible);

        // Close the Scanner Stream
        input.close();
    }
}
