package com.capgemini.training.arrays.level2;

// Creating Class with name ZaraEmployeeBonus to calculate employee bonuses,
// new salaries, and total payouts for Zara
import java.util.Scanner;

public class ZaraEmployeeBonus {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Define fixed constants and variables
        int numberOfEmployees = 10;
        int bonusThresholdYears = 5;
        double highBonusRate = 0.05;
        double lowBonusRate = 0.02;

        // Define arrays to store salaries, years of service, bonuses, and new salaries
        double[] salaries = new double[numberOfEmployees];
        double[] yearsOfService = new double[numberOfEmployees];
        double[] bonusAmounts = new double[numberOfEmployees];
        double[] newSalaries = new double[numberOfEmployees];

        // Define variables to store totals
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Take input for salary and years of service with validation
        for (int i = 0; i < numberOfEmployees; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");
            System.out.print("Salary: ");
            double salary = input.nextDouble();

            System.out.print("Years of Service: ");
            double years = input.nextDouble();

            // Validate salary and years of service
            if (salary <= 0 || years < 0) {
                System.err.println("Invalid input. Salary must be positive and years of service cannot be negative. Please enter again.");
                i--; // Decrement index to re-enter details for this employee
                continue;
            }

            salaries[i] = salary;
            yearsOfService[i] = years;
        }

        // Calculate bonus, new salary, and totals for all employees
        for (int i = 0; i < salaries.length; i++) {
            if (yearsOfService[i] > bonusThresholdYears) {
                bonusAmounts[i] = salaries[i] * highBonusRate;
            } else {
                bonusAmounts[i] = salaries[i] * lowBonusRate;
            }

            newSalaries[i] = salaries[i] + bonusAmounts[i];

            totalOldSalary += salaries[i];
            totalBonus += bonusAmounts[i];
            totalNewSalary += newSalaries[i];
        }

        // Display the totals
        System.out.println("\n--- Zara Bonus Payout Summary ---");
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total Bonus Payout: " + totalBonus);
        System.out.println("Total New Salary: " + totalNewSalary);

        // Close the Scanner Object
        input.close();
    }
}
