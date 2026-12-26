package com.capgemini.training.arrays.level1;

// Creating Class with name FootballTeamMeanHeight to calculate the mean height
// of 11 players in a football team
import java.util.Scanner;

public class FootballTeamMeanHeight {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Define team size and double array for heights
        int teamSize = 11;
        double[] heights = new double[teamSize];

        // Take input for heights of all players and validate
        System.out.println("Enter the heights of " + teamSize + " players:");
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height for player " + (i + 1) + ": ");
            double height = input.nextDouble();

            // Validate height input
            if (height <= 0) {
                System.err.println("Invalid height. Height must be positive.");
                input.close();
                System.exit(0);
            }
            heights[i] = height;
        }

        // Find the sum of all elements in the array
        double sum = 0.0;
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        // Calculate the mean height
        double meanHeight = sum / heights.length;

        // Display the mean height of the football team
        System.out.println("Mean height of the football team: " + meanHeight);

        // Close the Scanner Object
        input.close();
    }
}
