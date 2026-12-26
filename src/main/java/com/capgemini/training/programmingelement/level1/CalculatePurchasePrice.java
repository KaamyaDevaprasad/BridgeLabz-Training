package com.capgemini.training.programmingelement.level1;
import java.util.Scanner;

public class CalculatePurchasePrice {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variables for unit price and quantity
        double unitPrice;
        int quantity;

        // Take unit price and quantity as input
        System.out.print("Enter unit price: ");
        unitPrice = input.nextDouble();

        System.out.print("Enter quantity: ");
        quantity = input.nextInt();

        // Calculate total purchase price
        double totalPrice = unitPrice * quantity;

        // Display the purchase details
        System.out.println("The total purchase price is INR " +
                           totalPrice + " if the quantity " +
                           quantity + " and unit price is INR " +
                           unitPrice);

        input.close();
    }
}
