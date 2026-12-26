package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Checks the nature of a number.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class NumberNatureChecker {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        int number = input.nextInt();

        // Check whether the number is positive, negative or zero
        if (number > 0) {

            // Print positive
            System.out.println("The number is positive");

        } else if (number < 0) {

            // Print negative
            System.out.println("The number is negative");

        } else {

            // Print zero
            System.out.println("The number is zero");
        }

        // Close the Scanner Stream
        input.close();
    }
}
