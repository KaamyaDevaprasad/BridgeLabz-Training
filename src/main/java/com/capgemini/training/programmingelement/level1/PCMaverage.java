package com.capgemini.training.programmingelement.level1;
public class PCMaverage {
    public static void main(String[] args) {
         // Create variables for subject marks
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;

        // Create a variable for total subjects
        int totalSubjects = 3;

        // Calculate total and average marks
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;
        double averageMarks = (double) totalMarks / totalSubjects;

        // Display the average marks
        System.out.println("Sam's average mark in PCM is " +
                           averageMarks);
    }
    
}
