package com.capgemini.training.arrays.level2;

// Creating Class with name StudentGrades1D to compute percentages and grades
// for multiple students using 1D arrays
import java.util.Scanner;

public class StudentGrades1D {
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

        // Create arrays to store marks, percentages, and grades
        double[] physicsMarks = new double[numberOfStudents];
        double[] chemistryMarks = new double[numberOfStudents];
        double[] mathsMarks = new double[numberOfStudents];
        double[] percentages = new double[numberOfStudents];
        String[] grades = new String[numberOfStudents];
        int numberOfSubjects = 3;

        // Take input for marks in 3 subjects with validation
        for (int i = 0; i < numberOfStudents; i++) {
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

            physicsMarks[i] = physics;
            chemistryMarks[i] = chemistry;
            mathsMarks[i] = maths;
        }

        // Calculate percentage and grade for each student
        for (int i = 0; i < percentages.length; i++) {
            percentages[i] = (physicsMarks[i] + chemistryMarks[i] + mathsMarks[i]) / numberOfSubjects;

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
        System.out.println("\n--- Student Grades Summary ---");
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.printf("Student %d -> Physics: %.1f | Chemistry: %.1f | Maths: %.1f | Percentage: %.2f%% | Grade: %s%n",
                    (i + 1), physicsMarks[i], chemistryMarks[i], mathsMarks[i], percentages[i], grades[i]);
        }

        // Close the Scanner Object
        input.close();
    }
}
