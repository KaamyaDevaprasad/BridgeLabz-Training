package com.capgemini.training.arrays.level2;

// Creating Class with name StudentGrades2D to compute percentages and grades
// using a 2D array for student marks
import java.util.Scanner;

public class StudentGrades2D {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take input for number of students
        System.out.print("Enter the number of students: ");
        int numberOfStudents = input.nextInt();

        if (numberOfStudents <= 0) {
            System.err.println("Invalid Input. Number of students must be positive.");
            input.close();
            System.exit(0);
        }

        // Define number of subjects and 2D array to store marks
        int numberOfSubjects = 3;
        double[][] marks = new double[numberOfStudents][numberOfSubjects];
        double[] percentages = new double[numberOfStudents];
        String[] grades = new String[numberOfStudents];

        // Take input for marks in Physics (0), Chemistry (1), and Maths (2)
        for (int i = 0; i < marks.length; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1) + ":");
            System.out.print("Physics: ");
            double physics = input.nextDouble();

            System.out.print("Chemistry: ");
            double chemistry = input.nextDouble();

            System.out.print("Maths: ");
            double maths = input.nextDouble();

            if (physics < 0 || chemistry < 0 || maths < 0) {
                System.err.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }

            marks[i][0] = physics;
            marks[i][1] = chemistry;
            marks[i][2] = maths;
        }

        // Calculate percentage and grade using the 2D array
        for (int i = 0; i < marks.length; i++) {
            double total = 0.0;
            for (int j = 0; j < marks[i].length; j++) {
                total += marks[i][j];
            }
            percentages[i] = total / numberOfSubjects;

            if (percentages[i] >= 80) {
                grades[i] = "A";
            } else if (percentages[i] >= 70) {
                grades[i] = "B";
            } else if (percentages[i] >= 60) {
                grades[i] = "C";
            } else if (percentages[i] >= 50) {
                grades[i] = "D";
            } else if (percentages[i] >= 40) {
                grades[i] = "E";
            } else {
                grades[i] = "R";
            }
        }

        // Display marks, percentages, and grades of each student
        System.out.println("\n--- Student Grades Summary (2D Array) ---");
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("Student %d -> Physics: %.1f | Chemistry: %.1f | Maths: %.1f | Percentage: %.2f%% | Grade: %s%n",
                    (i + 1), marks[i][0], marks[i][1], marks[i][2], percentages[i], grades[i]);
        }

        // Close the Scanner Object
        input.close();
    }
}
