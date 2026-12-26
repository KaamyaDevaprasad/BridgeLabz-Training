package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

public class CalculateQuotientRemainder {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variables for two numbers
        int number1;
        int number2;

        // Take two numbers as input
        System.out.print("Enter first number: ");
        number1 = input.nextInt();

        System.out.print("Enter second number: ");
        number2 = input.nextInt();

        // Calculate quotient and remainder
        int quotient = number1 / number2;
        int remainder = number1 % number2;

        // Display the results
        System.out.println("The Quotient is " + quotient +
                           " and Remainder is " + remainder +
                           " of two numbers " + number1 +
                           " and " + number2);

        input.close();
    }
}
