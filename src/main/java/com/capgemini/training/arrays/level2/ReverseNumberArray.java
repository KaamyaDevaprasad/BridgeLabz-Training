package com.capgemini.training.arrays.level2;

// Creating Class with name ReverseNumberArray to reverse a number using arrays
import java.util.Scanner;

public class ReverseNumberArray {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take user input for a number
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();

        // Validate input
        if (number < 0) {
            System.err.println("Invalid Number. Please enter a non-negative integer.");
            input.close();
            System.exit(0);
        }

        // Find the count of digits in the number
        int count = 0;
        int temp = number;
        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                count++;
                temp /= 10;
            }
        }

        // Store the digits in an array (right-to-left order as extracted)
        int[] digits = new int[count];
        temp = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        // Create an array to store the elements in reverse order
        int[] reversedDigits = new int[count];
        for (int i = 0; i < digits.length; i++) {
            reversedDigits[i] = digits[digits.length - 1 - i];
        }

        // Display the reversed number using the digits array
        System.out.print("Reversed number: ");
        for (int i = 0; i < digits.length; i++) {
            System.out.print(digits[i]);
        }
        System.out.println();

        // Close the Scanner Object
        input.close();
    }
}
