package com.capgemini.training.arrays.level1;

// Creating Class with name Copy2DTo1DArray to copy elements of a 2D matrix
// into a single-dimensional array
import java.util.Scanner;

public class Copy2DTo1DArray {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take user input for rows and columns
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        // Validate rows and columns
        if (rows <= 0 || columns <= 0) {
            System.err.println("Invalid dimensions. Rows and columns must be positive.");
            input.close();
            System.exit(0);
        }

        // Declare the 2D Array (Matrix)
        int[][] matrix = new int[rows][columns];

        // Take user input for elements of the 2D array
        System.out.println("Enter the elements of the " + rows + "x" + columns + " matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        // Create a 1D array of size rows * columns and an index variable
        int[] singleArray = new int[rows * columns];
        int index = 0;

        // Loop through the 2D array using nested loops and copy into the 1D array
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                singleArray[index] = matrix[i][j];
                index++;
            }
        }

        // Display the elements of the 1D array
        System.out.println("Elements of the 1D Array:");
        for (int i = 0; i < singleArray.length; i++) {
            System.out.print(singleArray[i] + " ");
        }
        System.out.println();

        // Close the Scanner Object
        input.close();
    }
}