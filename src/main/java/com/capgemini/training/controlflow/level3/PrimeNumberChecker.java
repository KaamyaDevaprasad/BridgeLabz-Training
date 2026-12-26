package com.capgemini.training.controlflow.level3;
import java.util.Scanner;
/**
 * Checks if a given number is a prime number.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class PrimeNumberChecker {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Define boolean variable isPrime initialized to true
        boolean isPrime = true;

        // Prime number checks are done for numbers greater than 1
        if (number <= 1) {
            isPrime = false;
        } else {
            // Loop from 2 to number - 1 to check for exact divisors
            for (int i = 2; i < number; i++) {
                // Check if the remainder is zero
                if (number % i == 0) {
                    isPrime = false;
                    // Break out of the loop as the number is not prime
                    break;
                }
            }
        }

        // Print whether the number is prime or not
        if (isPrime) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }

        // Closing the Scanner Stream
        input.close();
    }
}
