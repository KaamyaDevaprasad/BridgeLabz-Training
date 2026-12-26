package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

public class ConvertFeetToYardsMiles {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create conversion factor variables
        int feetPerYard = 3;
        int yardsPerMile = 1760;

        // Take distance in feet as input
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        // Convert feet into yards
        double distanceInYards = distanceInFeet / feetPerYard;

        // Convert yards into miles
        double distanceInMiles = distanceInYards / yardsPerMile;

        // Display the results
        System.out.println("The distance in feet is " + distanceInFeet +
                           ", in yards is " + distanceInYards +
                           " and in miles is " + distanceInMiles);

        input.close();
    }
}

