package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Implements FizzBuzz using while loop.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
class FizzBuzzWhile {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for number
        int number = input.nextInt();

        // Define fixed values
        int one = 1;
        int three = 3;
        int five = 5;

        // Initialize counter
        int counter = one;

        // Check if the number is a positive integer
        if (number > 0) {

            // Iterate using while loop
            while (counter <= number) {

                // Check if the number is divisible by both 3 and 5
                if (counter % three == 0 && counter % five == 0) {

                    // Print FizzBuzz
                    System.out.println("FizzBuzz");

                } else if (counter % three == 0) {

                    // Print Fizz
                    System.out.println("Fizz");

                } else if (counter % five == 0) {

                    // Print Buzz
                    System.out.println("Buzz");

                } else {

                    // Print the number
                    System.out.println(counter);
                }

                // Increment counter
                counter++;
            }

        } else {

            // Print if the number is not positive
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner Stream
        input.close();
    }
}
