package com.capgemini.training.arrays.level2;

// Creating Class with name DigitFrequencyCounter to find the frequency of
// each digit in a number using arrays
import java.util.Scanner;

public class DigitFrequencyCounter {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take input for a number
        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();

        // Validate input
        if (number < 0) {
            System.err.println("Invalid Number. Please enter a non-negative integer.");
            input.close();
            System.exit(0);
        }

        // Find the count of digits in the number
        int count = 0;
        long temp = number;
        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                count++;
                temp /= 10;
            }
        }

        // Extract digits and save them in an array
        int[] digits = new int[count];
        temp = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        // Define frequency array of size 10 and count occurrences
        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        // Display the frequency of each digit that appears in the number
        System.out.println("\nDigit frequencies in " + number + ":");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + ": " + frequency[i] + " time(s)");
            }
        }

        // Close the Scanner Object
        input.close();
    }
}
