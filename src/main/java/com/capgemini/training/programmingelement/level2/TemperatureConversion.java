package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

public class TemperatureConversion {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variable for Celsius temperature
        double celsius;

        // Take Celsius temperature as input
        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();

        // Create conversion variables
        double conversionFactor = 9.0 / 5.0;
        double freezingPoint = 32;

        // Calculate Fahrenheit temperature
        double fahrenheitResult = (celsius * conversionFactor) +
                                  freezingPoint;

        // Display the result
        System.out.println("The " + celsius +
                           " celsius is " + fahrenheitResult +
                           " fahrenheit");

        input.close();
    }
}

