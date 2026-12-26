package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

public class CalculateIncome {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variables for salary and bonus
        double salary;
        double bonus;

        // Take salary and bonus as input
        System.out.print("Enter salary in INR: ");
        salary = input.nextDouble();

        System.out.print("Enter bonus in INR: ");
        bonus = input.nextDouble();

        // Calculate total income
        double totalIncome = salary + bonus;

        // Display income details
        System.out.println("The salary is INR " + salary +
                           " and bonus is INR " + bonus +
                           ". Hence Total Income is INR " +
                           totalIncome);

        input.close();
    }
}
