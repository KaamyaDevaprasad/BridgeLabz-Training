package com.capgemini.training.controlflow.level3;
import java.util.Scanner;
/**
 * Counts the number of digits in an integer.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class DigitCounter {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        System.out.print("Enter an integer: ");
        int origNumber = input.nextInt();

        // Define variable number and count initialized to zero
        int number = origNumber;
        int count = 0;

        // Handle edge case when input is 0
        if (number == 0) {
            count = 1;
        } else {
            // Use loop to iterate until number is not equal to 0
            while (number != 0) {
                // Remove the last digit from number
                number = number / 10;

                // Increase count by 1 in each iteration
                count++;
            }
        }

        // Display the count to show the number of digits
        System.out.println("The number of digits in " + origNumber + " is " + count);

        // Closing the Scanner Stream
        input.close();
    }
}
