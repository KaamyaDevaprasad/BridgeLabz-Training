package com.capgemini.training.controlflow.level3;
import java.util.Scanner;
/**
 * Performs arithmetic operations using switch...case.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class SwitchCaseCalculator {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input values for first, second, and operator op
        System.out.print("Enter first number: ");
        double first = input.nextDouble();

        System.out.print("Enter second number: ");
        double second = input.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Define variable to store the result
        double result = 0.0;

        // Perform specific operations based on op using switch...case
        switch (op) {
            case "+":
                result = first + second;
                System.out.println("Result: " + first + " + " + second + " = " + result);
                break;

            case "-":
                result = first - second;
                System.out.println("Result: " + first + " - " + second + " = " + result);
                break;

            case "*":
                result = first * second;
                System.out.println("Result: " + first + " * " + second + " = " + result);
                break;

            case "/":
                // Check to avoid division by zero
                if (second != 0) {
                    result = first / second;
                    System.out.println("Result: " + first + " / " + second + " = " + result);
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid Operator");
                break;
        }

        // Closing the Scanner Stream
        input.close();
    }
}
