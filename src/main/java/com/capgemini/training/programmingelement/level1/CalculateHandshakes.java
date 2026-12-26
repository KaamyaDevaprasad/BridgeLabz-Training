package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

public class CalculateHandshakes {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variable for number of students
        int numberOfStudents;

        // Take number of students as input
        System.out.print("Enter the number of students: ");
        numberOfStudents = input.nextInt();

        // Calculate maximum possible handshakes
        int numberOfHandshakes = (numberOfStudents *
                                  (numberOfStudents - 1)) / 2;

        // Display the result
        System.out.println("The maximum number of handshakes among " +
                           numberOfStudents + " students is " +
                           numberOfHandshakes);

        input.close();
    }
}

