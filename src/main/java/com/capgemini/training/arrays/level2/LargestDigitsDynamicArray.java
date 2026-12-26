package com.capgemini.training.arrays.level2;

// Creating Class with name LargestDigitsDynamicArray to store all digits
// using a dynamically resized array and find the largest and second-largest digits
import java.util.Scanner;

public class LargestDigitsDynamicArray {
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

        // Define initial maxDigit, array, and index
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract all digits and resize array if needed
        long tempNumber = number;
        while (tempNumber != 0) {
            // If index equals maxDigit, increase maxDigit by 10 and resize array
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];

                // Copy existing digits into temp array
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }

            // Store the last digit and remove it from tempNumber
            digits[index] = (int) (tempNumber % 10);
            tempNumber /= 10;
            index++;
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
