package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

public class CalculateUserDiscount {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variables for fee and discount percentage
        double fee;
        double discountPercent;

        // Take fee and discount percentage as input
        System.out.print("Enter student fee: ");
        fee = input.nextDouble();

        System.out.print("Enter discount percentage: ");
        discountPercent = input.nextDouble();

        // Calculate discount amount
        double discount = (fee * discountPercent) / 100;

        // Calculate final discounted fee
        double discountedFee = fee - discount;

        // Display discount details
        System.out.println("The discount amount is INR " + discount +
                           " and final discounted fee is INR " +
                           discountedFee);

        input.close();
    }
}
