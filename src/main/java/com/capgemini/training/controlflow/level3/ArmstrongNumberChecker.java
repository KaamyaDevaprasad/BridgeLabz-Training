package com.capgemini.training.controlflow.level3;
import java.util.Scanner;
/**
 * Checks if a given number is an Armstrong number.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class ArmstrongNumberChecker {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Define sum variable initialized to zero and originalNumber assigned to number
        int sum = 0;
        int originalNumber = number;

        // Use while loop till originalNumber is not equal to zero
        while (originalNumber != 0) {
            // Find each digit using modulus operation
            int digit = originalNumber % 10;

            // Find the cube of the digit and add it to sum
            sum = sum + (digit * digit * digit);

            // Remove the last digit using division operation
            originalNumber = originalNumber / 10;
        }

        // Check if the original input number and the sum are the same
        if (number == sum) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }

        // Closing the Scanner Stream
        input.close();
    }
}
