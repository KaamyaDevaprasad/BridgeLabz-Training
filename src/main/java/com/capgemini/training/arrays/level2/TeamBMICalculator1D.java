package com.capgemini.training.arrays.level2;

// Creating Class with name TeamBMICalculator1D to calculate BMI and weight
// status for multiple persons using 1D arrays
import java.util.Scanner;

public class TeamBMICalculator1D {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take input for number of persons
        System.out.print("Enter the number of persons: ");
        int numberOfPersons = input.nextInt();

        if (numberOfPersons <= 0) {
            System.err.println("Invalid Input. Number of persons must be positive.");
            input.close();
            System.exit(0);
        }

        // Create arrays to store weight (kg), height (m), BMI, and weight status
        double[] weights = new double[numberOfPersons];
        double[] heights = new double[numberOfPersons];
        double[] bmiValues = new double[numberOfPersons];
        String[] weightStatus = new String[numberOfPersons];

        // Take input for weight and height of each person
        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("\nEnter details for Person " + (i + 1) + ":");
            System.out.print("Weight (in kg): ");
            double weight = input.nextDouble();

            System.out.print("Height (in meters): ");
            double height = input.nextDouble();

            if (weight <= 0 || height <= 0) {
                System.err.println("Invalid input. Weight and height must be positive. Please enter again.");
                i--;
                continue;
            }

            weights[i] = weight;
            heights[i] = height;
        }

        // Calculate BMI and determine weight status for each person
        for (int i = 0; i < bmiValues.length; i++) {
            bmiValues[i] = weights[i] / (heights[i] * heights[i]);

            if (bmiValues[i] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmiValues[i] >= 18.5 && bmiValues[i] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmiValues[i] >= 25.0 && bmiValues[i] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display height, weight, BMI, and weight status of each person
        System.out.println("\n--- Team BMI Report ---");
        for (int i = 0; i < numberOfPersons; i++) {
            System.out.printf("Person %d -> Height: %.2f m | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                    (i + 1), heights[i], weights[i], bmiValues[i], weightStatus[i]);
        }

        // Close the Scanner Object
        input.close();
    }
}
