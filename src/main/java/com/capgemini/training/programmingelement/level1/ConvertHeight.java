package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

public class ConvertHeight {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variables for conversion factors
        double cmPerInch = 2.54;
        int inchesPerFoot = 12;

        // Take height input from user
        System.out.print("Enter your height in centimeters: ");
        double heightInCm = input.nextDouble();

        // Convert centimeters into total inches
        double totalInches = heightInCm / cmPerInch;

        // Calculate feet and remaining inches
        int feet = (int) totalInches / inchesPerFoot;
        double inches = totalInches - (feet * inchesPerFoot);

        // Display converted height
        System.out.println("Your Height in cm is " + heightInCm +
                           " while in feet is " + feet +
                           " and inches is " + inches);

        input.close();
    }
}

