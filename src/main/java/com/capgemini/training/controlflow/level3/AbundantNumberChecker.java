package com.capgemini.training.controlflow.level3;
import java.util.Scanner;
/**
 * Checks if a given number is an Abundant Number.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class AbundantNumberChecker {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Create an integer variable sum with initial value 0
        int sum = 0;

        // Run a for loop from i = 1 to i < number
        for (int i = 1; i < number; i++) {
            // Check if number is divisible by i
            if (number % i == 0) {
                // Add divisor i to sum
                sum += i;
            }
        }

        // Outside the loop, check if sum is greater than number
        if (sum > number) {
            System.out.println(number + " is an Abundant Number");
        } else {
            System.out.println(number + " is Not an Abundant Number");
        }

        // Closing the Scanner Stream
        input.close();
    }
}
