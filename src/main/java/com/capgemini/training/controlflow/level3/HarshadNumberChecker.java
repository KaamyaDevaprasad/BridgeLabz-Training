package com.capgemini.training.controlflow.level3;
import java.util.Scanner;
/**
 * Checks if a given number is a Harshad Number.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class HarshadNumberChecker {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        System.out.print("Enter a number: ");
        int origNumber = input.nextInt();

        // Define working variable number and sum initialized to zero
        int number = origNumber;
        int sum = 0;

        // Run while loop to access each digit of number
        while (number != 0) {
            // Use number % 10 to find each digit from last
            int digit = number % 10;

            // Add each digit to sum
            sum += digit;

            // Remove last digit from number
            number = number / 10;
        }

        // Check if the original number is perfectly divisible by the sum
        if (sum != 0 && origNumber % sum == 0) {
            System.out.println(origNumber + " is a Harshad Number");
        } else {
            System.out.println(origNumber + " is Not a Harshad Number");
        }

        // Closing the Scanner Stream
        input.close();
    }
}
