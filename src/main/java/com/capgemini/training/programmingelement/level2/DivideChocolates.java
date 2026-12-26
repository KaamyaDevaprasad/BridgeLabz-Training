package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

public class DivideChocolates {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variables for chocolates and children
        int numberOfChocolates;
        int numberOfChildren;

        // Take chocolates and children as input
        System.out.print("Enter number of chocolates: ");
        numberOfChocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        numberOfChildren = input.nextInt();

        // Calculate chocolates per child
        int chocolatesPerChild = numberOfChocolates /
                                 numberOfChildren;

        // Calculate remaining chocolates
        int remainingChocolates = numberOfChocolates %
                                  numberOfChildren;

        // Display the results
        System.out.println("The number of chocolates each child gets is " +
                           chocolatesPerChild +
                           " and the number of remaining chocolates are " +
                           remainingChocolates);

        input.close();
    }
}

