package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Performs rocket countdown using for loop.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class RocketCountdownFor {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get the starting countdown value
        int counter = input.nextInt();

        // Define the stopping value
        int stoppingValue = 1;

        // Run for loop to perform countdown
        for (int number = counter; number >= stoppingValue; number--) {

            // Print the current countdown value
            System.out.println(number);
        }

        // Close the Scanner Stream
        input.close();
    }
}
