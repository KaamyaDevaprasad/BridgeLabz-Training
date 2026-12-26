package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

public class CalculateTriangleArea {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variables for base and height
        double baseInInches;
        double heightInInches;

        // Create conversion factor
        double cmPerInch = 2.54;

        // Take base and height as input
        System.out.print("Enter base in inches: ");
        baseInInches = input.nextDouble();

        System.out.print("Enter height in inches: ");
        heightInInches = input.nextDouble();

        // Calculate area in square inches
        double areaInSquareInches = 0.5 * baseInInches *
                                    heightInInches;

        // Convert base and height into centimeters
        double baseInCm = baseInInches * cmPerInch;
        double heightInCm = heightInInches * cmPerInch;

        // Calculate area in square centimeters
        double areaInSquareCm = 0.5 * baseInCm * heightInCm;

        // Display the results
        System.out.println("The area of the triangle in square inches is " +
                           areaInSquareInches +
                           " and in square centimeters is " +
                           areaInSquareCm);

        input.close();
    }
}

