package com.capgemini.training.arrays.level1;

// Creating Class with name OddEvenArrays to separate and display odd and even
// numbers between 1 and a given natural number
import java.util.Scanner;

public class OddEvenArrays {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get integer input from the user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate for Natural Number (positive integer >= 1)
        if (number <= 0) {
            System.err.println("Invalid Input. Please enter a natural number greater than 0.");
            input.close();
            System.exit(0);
        }

        // Create integer arrays for even and odd numbers with size = number / 2 + 1
        int arraySize = (number / 2) + 1;
        int[] oddNumbers = new int[arraySize];
        int[] evenNumbers = new int[arraySize];

        // Create index variables initialized to zero
        int oddIndex = 0;
        int evenIndex = 0;

        // Iterate from 1 to number and save odd/even numbers into respective arrays
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        // Print the odd numbers array using oddIndex
        System.out.print("Odd numbers: ");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }

        // Print the even numbers array using evenIndex
        System.out.print("\nEven numbers: ");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();

        // Close the Scanner Object
        input.close();
    }
}
