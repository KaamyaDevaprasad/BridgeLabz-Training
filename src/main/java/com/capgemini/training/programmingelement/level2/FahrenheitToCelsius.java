package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

class FahrenheitToCelsius {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variable for Fahrenheit temperature
        double fahrenheit;

        // Take Fahrenheit temperature as input
        System.out.print("Enter temperature in Fahrenheit: ");
        fahrenheit = input.nextDouble();

        // Create conversion variables
        double conversionFactor = 5.0 / 9.0;
        double freezingPoint = 32;

        // Calculate Celsius temperature
        double celsiusResult = (fahrenheit - freezingPoint) *
                               conversionFactor;

        // Display the result
        System.out.println("The " + fahrenheit +
                           " fahrenheit is " + celsiusResult +
                           " celsius");

        input.close();
    }
}

