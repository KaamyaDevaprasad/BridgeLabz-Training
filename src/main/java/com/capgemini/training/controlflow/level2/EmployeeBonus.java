package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Calculates employee bonus.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class EmployeeBonus {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get employee salary and years of service
        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();

        // Define bonus percentage and minimum service years
        double bonusPercentage = 5.0;
        int minimumServiceYears = 5;

        // Initialize bonus amount
        double bonusAmount = 0.0;

        // Check whether employee has more than 5 years of service
        if (yearsOfService > minimumServiceYears) {

            // Calculate bonus amount
            bonusAmount = salary * bonusPercentage / 100;
        }

        // Print the bonus amount
        System.out.println("The bonus amount is " + bonusAmount);

        // Close the Scanner Stream
        input.close();
    }
}

