package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

public class CalculateSquareSide {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variable for perimeter
        double perimeter;

        // Take perimeter as input
        System.out.print("Enter the perimeter of the square: ");
        perimeter = input.nextDouble();

        // Create variable for number of sides
        int numberOfSides = 4;

        // Calculate the length of one side
        double side = perimeter / numberOfSides;

        // Display the result
        System.out.println("The length of the side is " + side +
                           " whose perimeter is " + perimeter);

        input.close();
    }
}

