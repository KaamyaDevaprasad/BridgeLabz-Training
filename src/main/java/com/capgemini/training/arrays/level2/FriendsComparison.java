package com.capgemini.training.arrays.level2;

// Creating Class with name FriendsComparison to find the youngest and tallest
// among Amar, Akbar, and Anthony
import java.util.Scanner;

public class FriendsComparison {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Define friend names and arrays for ages and heights
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        // Take user input for age and height with validation
        for (int i = 0; i < names.length; i++) {
            System.out.println("\nEnter details for " + names[i] + ":");
            System.out.print("Age: ");
            int age = input.nextInt();

            System.out.print("Height (in cm): ");
            double height = input.nextDouble();

            if (age <= 0 || height <= 0) {
                System.err.println("Invalid input. Age and height must be positive.");
                input.close();
                System.exit(0);
            }

            ages[i] = age;
            heights[i] = height;
        }

        // Initialize indices for youngest and tallest friends
        int youngestIndex = 0;
        int tallestIndex = 0;

        // Loop through the arrays to find the youngest and tallest
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        // Display the results
        System.out.println("\nYoungest friend: " + names[youngestIndex] + " (Age: " + ages[youngestIndex] + ")");
        System.out.println("Tallest friend: " + names[tallestIndex] + " (Height: " + heights[tallestIndex] + " cm)");

        // Close the Scanner Object
        input.close();
    }
}