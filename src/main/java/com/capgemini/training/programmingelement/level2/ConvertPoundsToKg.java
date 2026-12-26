package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

public class ConvertPoundsToKg {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variable for weight in pounds
        double weight;

        // Take weight as input
        System.out.print("Enter weight in pounds: ");
        weight = input.nextDouble();

        // Create conversion factor
        double conversionFactor = 2.2;

        // Calculate weight in kilograms
        double weightInKg = weight / conversionFactor;

        // Display the converted weight
        System.out.println("The weight of the person in pound is " +
                           weight + " and in kg is " + weightInKg);

        input.close();
    }
}
