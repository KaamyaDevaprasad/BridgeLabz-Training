package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Performs rocket countdown.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class RocketCountdownWhile {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get the starting countdown value
        int counter = input.nextInt();

        // Define the stopping value
        int stoppingValue = 1;

        // Check whether counter is greater than or equal to 1
        while (counter >= stoppingValue) {

            // Print the current countdown value
            System.out.println(counter);

            // Decrement the counter
            counter--;
        }

        // Close the Scanner Stream
        input.close();
    }
}
