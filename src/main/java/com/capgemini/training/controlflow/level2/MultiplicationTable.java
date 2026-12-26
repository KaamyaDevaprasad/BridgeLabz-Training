package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Prints multiplication table.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class MultiplicationTable {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        int number = input.nextInt();

        // Define starting and ending values
        int startValue = 6;
        int endValue = 9;

        // Run for loop from 6 to 9
        for (int counter = startValue; counter <= endValue; counter++) {

            // Calculate multiplication result
            int result = number * counter;

            // Print multiplication table
            System.out.println(number + " * " + counter
                    + " = " + result);
        }

        // Close the Scanner Stream
        input.close();
    }
}

