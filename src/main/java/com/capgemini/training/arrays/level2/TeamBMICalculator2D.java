package com.capgemini.training.arrays.level2;

// Creating Class with name TeamBMICalculator2D to calculate BMI and weight
// status using a 2D array
import java.util.Scanner;

public class TeamBMICalculator2D {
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

        // Create 2D array for [weight, height, BMI] and 1D array for weight status
        double[][] personData = new double[numberOfPersons][3];
        String[] weightStatus = new String[numberOfPersons];

        // Take input for weight and height with validation
        for (int i = 0; i < personData.length; i++) {
            System.out.println("\nEnter details for Person " + (i + 1) + ":");
            System.out.print("Weight (in kg): ");
            double weight = input.nextDouble();

            System.out.print("Height (in meters): ");
            double height = input.nextDouble();

            if (weight <= 0 || height <= 0) {
                System.err.println("Invalid input. Please enter positive values.");
                i--;
                continue;
            }

            personData[i][0] = weight;
            personData[i][1] = height;
        }

        // Calculate BMI and weight status for each person
        for (int i = 0; i < personData.length; i++) {
            double weight = personData[i][0];
            double height = personData[i][1];
            double bmi = weight / (height * height);
            personData[i][2] = bmi;

            if (bmi <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi >= 18.5 && bmi <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmi >= 25.0 && bmi <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display height, weight, BMI, and status of each person
        System.out.println("\n--- Team BMI Report (2D Array) ---");
        for (int i = 0; i < personData.length; i++) {
            System.out.printf("Person %d -> Height: %.2f m | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                    (i + 1), personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
        }

        // Close the Scanner Object
        input.close();
    }
}
