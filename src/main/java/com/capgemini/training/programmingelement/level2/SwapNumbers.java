package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

class SwapNumbers {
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

        // Create temporary variable
        int temporaryNumber;

        // Swap the two numbers
        temporaryNumber = number1;
        number1 = number2;
        number2 = temporaryNumber;

        // Display swapped numbers
        System.out.println("The swapped numbers are " +
                           number1 + " and " + number2);

        input.close();
    }
}

