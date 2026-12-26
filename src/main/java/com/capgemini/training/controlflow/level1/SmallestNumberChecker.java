package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Checks if the first number is smallest.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class SmallestNumberChecker {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get three input values
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Check if the first number is smaller than the other two
        boolean isFirstSmallest =
                (number1 < number2 && number1 < number3);

        // Print the result
        System.out.println("Is the first number the smallest? "
                + isFirstSmallest);

        // Close the Scanner Stream
        input.close();
    }
}
