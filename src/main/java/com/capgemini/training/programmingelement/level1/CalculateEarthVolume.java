package com.capgemini.training.programmingelement.level1;
public class CalculateEarthVolume {
    public static void main(String[] args) {

        // Create variables for Earth's radius and conversion factor
        double radiusInKm = 6378;
        double pi = 3.14159;
        double conversionFactor = 1.6;

        // Calculate volume in cubic kilometers
        double earthVolumeInKm = (4.0 / 3.0) * pi *
                                 radiusInKm * radiusInKm * radiusInKm;

        // Convert radius into miles
        double radiusInMiles = radiusInKm / conversionFactor;

        // Calculate volume in cubic miles
        double earthVolumeInMiles = (4.0 / 3.0) * pi *
                                    radiusInMiles * radiusInMiles *
                                    radiusInMiles;

        // Display Earth's volume
        System.out.println("The volume of earth in cubic kilometers is " +
                           earthVolumeInKm +
                           " and cubic miles is " + earthVolumeInMiles);
    }
}
