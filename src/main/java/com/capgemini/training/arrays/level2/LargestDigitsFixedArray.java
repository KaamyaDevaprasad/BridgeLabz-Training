package com.capgemini.training.arrays.level2;

// Creating Class with name LargestDigitsFixedArray to store up to 10 digits
// of a number and find the largest and second-largest digits
import java.util.Scanner;

public class LargestDigitsFixedArray {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take user input for a number
        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();

        // Validate input
        if (number < 0) {
            System.err.println("Invalid Number. Please enter a non-negative integer.");
            input.close();
            System.exit(0);
        }

        // Define array with maxDigit initially set to 10 and index to 0
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract digits and store them in the array
        long tempNumber = number;
        while (tempNumber != 0) {
            int digit = (int) (tempNumber % 10);
            digits[index] = digit;
            tempNumber /= 10;
            index++;

            // Break if index equals maxDigit
            if (index == maxDigit) {
                break;
            }
        }

        // Initialize largest and secondLargest to zero
        int largest = 0;
        int secondLargest = 0;

        // Loop through the stored digits to find largest and second largest
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        // Display the largest and second-largest digits
        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);

        // Close the Scanner Object
        input.close();
    }
}
