package com.capgemini.training.programmingelement.level1;
public class DividePens {
    public static void main(String[] args) {

        // Create variables for pens and students
        int totalPens = 14;
        int totalStudents = 3;

        // Calculate pens per student
        int pensPerStudent = totalPens / totalStudents;

        // Calculate remaining pens
        int remainingPens = totalPens % totalStudents;

        // Display the results
        System.out.println("The Pen Per Student is " +
                           pensPerStudent +
                           " and the remaining pen not distributed is " +
                           remainingPens);
    }
}

