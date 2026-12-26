package com.capgemini.training.controlflow.level3;
import java.util.Scanner;
/**
 * Computes percentage, grade, and remarks from 3 subject marks.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class StudentGradeCalculator {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input values for marks in 3 subjects
        System.out.print("Enter Physics marks: ");
        double physicsMarks = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistryMarks = input.nextDouble();

        System.out.print("Enter Maths marks: ");
        double mathsMarks = input.nextDouble();

        // Define fixed total number of subjects and compute total and percentage
        int numberOfSubjects = 3;
        double totalMarks = physicsMarks + chemistryMarks + mathsMarks;
        double averagePercentage = totalMarks / numberOfSubjects;

        // Define variables to store grade and remarks
        String grade = "";
        String remarks = "";

        // Determine grade and remarks based on percentage guidelines
        if (averagePercentage >= 80) {
            grade = "A";
            remarks = "(Level 4, above agency-normalized standards)";
        } else if (averagePercentage >= 70) {
            grade = "B";
            remarks = "(Level 3, at agency-normalized standards)";
        } else if (averagePercentage >= 60) {
            grade = "C";
            remarks = "(Level 2, below, but approaching agency-normalized standards)";
        } else if (averagePercentage >= 50) {
            grade = "D";
            remarks = "(Level 1, well below agency-normalized standards)";
        } else if (averagePercentage >= 40) {
            grade = "E";
            remarks = "(Level 1-, too below agency-normalized standards)";
        } else {
            grade = "R";
            remarks = "(Remedial standards)";
        }

        // Print the Average Mark, Grade, and Remarks
        System.out.println("Average Mark / Percentage: " + averagePercentage + "%");
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        // Closing the Scanner Stream
        input.close();
    }
}
