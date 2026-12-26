package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Identifies odd and even numbers.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class OddEvenChecker {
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

            // Iterate from 1 to the given number
            for (int counter = one; counter <= number; counter++) {

                // Check whether the number is even or odd
                if (counter % two == 0) {

                    // Print even number
                    System.out.println(counter + " is an even number");

                } else {

                    // Print odd number
                    System.out.println(counter + " is an odd number");
                }
            }

        } else {

            // Print if the number is not natural
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        // Close the Scanner Stream
        input.close();
    }
}
