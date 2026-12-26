package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

public class CalculateSimpleInterest {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variables for principal, rate and time
        double principal;
        double rate;
        double time;

        // Take principal, rate and time as input
        System.out.print("Enter principal amount: ");
        principal = input.nextDouble();

        System.out.print("Enter rate of interest: ");
        rate = input.nextDouble();

        System.out.print("Enter time in years: ");
        time = input.nextDouble();

        // Calculate simple interest
        double simpleInterest = (principal * rate * time) / 100;

        // Display the result
        System.out.println("The Simple Interest is " + simpleInterest +
                           " for Principal " + principal +
                           ", Rate of Interest " + rate +
                           " and Time " + time);

        input.close();
    }
}

