package com.capgemini.training.arrays.level1;

// Creating Class with name MultiplicationTable to store and display the
// multiplication table of a number from 1 to 10
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input for the number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Define array size and array to store multiplication results
        int tableSize = 10;
        int[] multiplicationResults = new int[tableSize];

        // Run a loop from 1 to 10 and store the results in the array
        for (int i = 0; i < multiplicationResults.length; i++) {
            int multiplier = i + 1;
            multiplicationResults[i] = number * multiplier;
        }

        // Display the result from the array in the required format
        System.out.println("Multiplication Table for " + number + ":");
        for (int i = 0; i < multiplicationResults.length; i++) {
            int multiplier = i + 1;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResults[i]);
        }

        // Close the Scanner Object
        input.close();
    }
}
