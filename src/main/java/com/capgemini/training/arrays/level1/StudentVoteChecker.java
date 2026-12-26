package com.capgemini.training.arrays.level1;

// Creating Class with name StudentVoteChecker to check voting eligibility
// for 10 students using an array
import java.util.Scanner;

public class StudentVoteChecker {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Define number of students and voting age threshold
        int numberOfStudents = 10;
        int votingAge = 18;
        int[] ages = new int[numberOfStudents];

        // Take user input for each student's age
        System.out.println("Enter the ages of " + numberOfStudents + " students:");
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age for student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // Loop through the array using length property to validate and check eligibility
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.out.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= votingAge) {
                System.out.println("The student with the age " + ages[i] + " can vote.");
            } else {
                System.out.println("The student with the age " + ages[i] + " cannot vote.");
            }
        }

        // Close the Scanner Object
        input.close();
    }
}
