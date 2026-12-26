package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

public class IntOperation {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create integer variables
        int a;
        int b;
        int c;

        // Take three numbers as input
        System.out.print("Enter value of a: ");
        a = input.nextInt();

        System.out.print("Enter value of b: ");
        b = input.nextInt();

        System.out.print("Enter value of c: ");
        c = input.nextInt();

        // Perform integer operations
        int operation1 = a + b * c;
        int operation2 = a * b + c;
        int operation3 = c + a / b;
        int operation4 = a % b + c;

        // Display the results
        System.out.println("The results of Int Operations are " +
                           operation1 + ", " + operation2 + ", " +
                           operation3 + ", and " + operation4);

        input.close();
    }
}
