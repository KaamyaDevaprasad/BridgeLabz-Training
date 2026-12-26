package com.capgemini.training.arrays.level1;

// Creating Class with name MultiplicationTableSixToNine to compute and display
// the multiplication table of a number from 6 to 9
import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take integer input for number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Define range variables and array to store results
        int startMultiplier = 6;
        int endMultiplier = 9;
        int size = (endMultiplier - startMultiplier) + 1;
        int[] multiplicationResult = new int[size];

        // Find the multiplication table from 6 to 9 and save in the array
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            multiplicationResult[i] = number * multiplier;
        }

        // Display the result from the array
        System.out.println("Multiplication Table of " + number + " from " + startMultiplier + " to " + endMultiplier + ":");
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
        }

        // Close the Scanner Object
        input.close();
    }
}
