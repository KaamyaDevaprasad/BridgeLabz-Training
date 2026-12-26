package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

public class CalculateParkRounds {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variables for three sides
        double side1;
        double side2;
        double side3;

        // Take side measurements as input
        System.out.print("Enter first side in meters: ");
        side1 = input.nextDouble();

        System.out.print("Enter second side in meters: ");
        side2 = input.nextDouble();

        System.out.print("Enter third side in meters: ");
        side3 = input.nextDouble();

        // Calculate perimeter of triangular park
        double perimeter = side1 + side2 + side3;

        // Create variable for required running distance
        double distanceInKm = 5;
        double metersPerKm = 1000;

        // Convert running distance into meters
        double totalDistance = distanceInKm * metersPerKm;

        // Calculate number of rounds
        double numberOfRounds = totalDistance / perimeter;

        // Display the result
        System.out.println("The total number of rounds the athlete " +
                           "will run is " + numberOfRounds +
                           " to complete 5 km");

        input.close();
    }
}
