package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

public class DoubleOpt {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create double variables
        double a;
        double b;
        double c;

        // Take three numbers as input
        System.out.print("Enter value of a: ");
        a = input.nextDouble();

        System.out.print("Enter value of b: ");
        b = input.nextDouble();

        System.out.print("Enter value of c: ");
        c = input.nextDouble();

        // Perform double operations
        double operation1 = a + b * c;
        double operation2 = a * b + c;
        double operation3 = c + a / b;
        double operation4 = a % b + c;

        // Display the results
        System.out.println("The results of Double Operations are " +
                           operation1 + ", " + operation2 + ", " +
                           operation3 + ", and " + operation4);

        input.close();
    }
}

