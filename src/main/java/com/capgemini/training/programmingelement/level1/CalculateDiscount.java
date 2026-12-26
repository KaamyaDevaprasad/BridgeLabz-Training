package com.capgemini.training.programmingelement.level1;
public class CalculateDiscount {
    public static void main(String[] args) {

        // Create variables for fee and discount percentage
        double fee = 125000;
        double discountPercent = 10;

        // Calculate discount amount
        double discount = (fee * discountPercent) / 100;

        // Calculate final discounted fee
        double discountedFee = fee - discount;

        // Display the discount details
        System.out.println("The discount amount is INR " + discount +
                           " and final discounted fee is INR " +
                           discountedFee);
    }
}
