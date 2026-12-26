package com.capgemini.training.controlflow.level3;
import java.util.Scanner;
/**
 * Calculates BMI and determine the weight status of a person.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class BMICalculator {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input values for weight in kg and height in cm
        System.out.print("Enter weight in kg: ");
        double weightKg = input.nextDouble();

        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        // Convert height from cm to meters
        double heightInMeters = heightCm / 100.0;

        // Calculate BMI using the formula weight / (height * height)
        double bmi = weightKg / (heightInMeters * heightInMeters);

        // Define variable to store weight status
        String weightStatus = "";

        // Determine the weight status using the given table
        if (bmi <= 18.4) {
            weightStatus = "Underweight";
        } else if (bmi >= 18.5 && bmi <= 24.9) {
            weightStatus = "Normal";
        } else if (bmi >= 25.0 && bmi <= 39.9) {
            weightStatus = "Overweight";
        } else {
            weightStatus = "Obese";
        }

        // Display the BMI and corresponding weight status
        System.out.println("BMI: " + bmi);
        System.out.println("Weight Status: " + weightStatus);

        // Closing the Scanner Stream
        input.close();
    }
}
