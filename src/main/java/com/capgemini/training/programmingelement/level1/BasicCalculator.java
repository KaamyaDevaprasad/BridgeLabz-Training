package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variables for two numbers
        double number1;
        double number2;

        // Take two numbers as input
        System.out.print("Enter first number: ");
        number1 = input.nextDouble();

        System.out.print("Enter second number: ");
        number2 = input.nextDouble();

        // Perform arithmetic operations
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        double division = number1 / number2;

        // Display the results
        System.out.println("The addition, subtraction, multiplication " +
                           "and division value of 2 numbers " +
                           number1 + " and " + number2 + " is " +
                           addition + ", " + subtraction + ", " +
                           multiplication + ", and " + division);

        input.close();
    }
}
