package com.capgemini.training.programmingelement.level1;
public class KilometerToMiles {
    public static void main(String[] args) {

        // Create a variable for distance in kilometers
        double distanceInKm = 10.8;

        // Create a variable for conversion factor
        double conversionFactor = 1.6;

        // Calculate distance in miles
        double distanceInMiles = distanceInKm / conversionFactor;

        // Display the converted distance
        System.out.println("The distance " + distanceInKm +
                           " km in miles is " + distanceInMiles);
    }
}
