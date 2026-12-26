package com.capgemini.training.arrays.level1;

// Creating Class with name FizzBuzzArray to store and display FizzBuzz results
// in a String array
import java.util.Scanner;

public class FizzBuzzArray {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take user input for a positive integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate that the number is a positive integer
        if (number <= 0) {
            System.err.println("Invalid Input. Please enter a positive integer.");
            input.close();
            System.exit(0);
        }

        // Create a String array to save results from 0 to number
        String[] results = new String[number + 1];

        // Loop from 0 to number and populate the String array
        for (int i = 0; i < results.length; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        // Loop through the array to display the results based on index position
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }

        // Close the Scanner Object
        input.close();
    }
}
