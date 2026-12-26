package com.capgemini.training.arrays.level1;

// Creating Class with name StoreAndSumNumbers to store up to 10 positive numbers
// and compute their total sum
import java.util.Scanner;

public class StoreAndSumNumbers {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Define array of size 10, total initialized to 0.0, and index initialized to 0
        int maxSize = 10;
        double[] values = new double[maxSize];
        double total = 0.0;
        int index = 0;

        // Infinite while loop to take user entries
        while (true) {
            // Break if the array limit is reached
            if (index == values.length) {
                System.out.println("Maximum limit of " + maxSize + " numbers reached.");
                break;
            }

            System.out.print("Enter a positive number (0 or negative to stop): ");
            double userInput = input.nextDouble();

            // Break if the user enters 0 or a negative number
            if (userInput <= 0) {
                break;
            }

            // Store the number in the array and increment the index
            values[index] = userInput;
            index++;
        }

        // Display the stored numbers and calculate the total
        System.out.println("Numbers entered:");
        for (int i = 0; i < index; i++) {
            System.out.print(values[i] + " ");
            total += values[i];
        }

        // Display the total sum
        System.out.println("\nTotal Sum: " + total);

        // Close the Scanner Object
        input.close();
    }
}
