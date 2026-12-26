package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
/**
 * Checks voting eligibility
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class VotingEligibility {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get input value for age
        int age = input.nextInt();

        // Define the minimum voting age
        int minimumAge = 18;

        // Check voting eligibility
        if (age >= minimumAge) {

            // Print if the person can vote
            System.out.println("The person's age is " + age
                    + " and can vote.");

        } else {

            // Print if the person cannot vote
            System.out.println("The person's age is " + age
                    + " and cannot vote.");
        }

        // Close the Scanner Stream
        input.close();
    }
}
