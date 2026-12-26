package com.capgemini.training.arrays.level1;

// Creating Class with name FactorFinder to find and store factors of a number
// using a dynamically resized array
import java.util.Scanner;

public class FactorFinder {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take input for the number
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate user input
        if (number <= 0) {
            System.err.println("Invalid Number. Please enter a positive integer.");
            input.close();
            System.exit(0);
        }

        // Initialize maxFactor to 10, factors array, and index variable
        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // Loop through numbers from 1 to number to find factors
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                // Check if array is full and needs resizing
                if (index == maxFactor) {
                    maxFactor = maxFactor * 2;
                    int[] temp = new int[maxFactor];

                    // Copy existing elements into temp array
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    // Assign factors array to the resized temp array
                    factors = temp;
                }
                // Store the factor and increment index
                factors[index] = i;
                index++;
            }
        }

        // Display the factors of the number
        System.out.print("Factors of " + number + ": ");
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println();

        // Close the Scanner Object
        input.close();
    }
}
