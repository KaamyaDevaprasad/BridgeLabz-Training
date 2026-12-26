package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

public class ConvertDistance {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variable for kilometer input
        double km;

        // Create variable for conversion factor
        double conversionFactor = 1.6;

        // Take kilometer input from user
        System.out.print("Enter distance in kilometers: ");
        km = input.nextDouble();

        // Calculate distance in miles
        double miles = km / conversionFactor;

        // Display the converted distance
        System.out.println("The total miles is " + miles +
                           " mile for the given " + km + " km");

        input.close();
    }
}

