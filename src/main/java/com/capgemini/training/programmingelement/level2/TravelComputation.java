package com.capgemini.training.programmingelement.level2;
import java.util.Scanner;

public class TravelComputation {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Create variable for traveller's name
        String name;

        // Take traveller's name as input
        System.out.print("Enter traveller's name: ");
        name = input.nextLine();

        // Create variables for cities
        String fromCity;
        String viaCity;
        String toCity;

        // Take city names as input
        System.out.print("Enter starting city: ");
        fromCity = input.nextLine();

        System.out.print("Enter intermediate city: ");
        viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        toCity = input.nextLine();

        // Create variables for distances
        double distanceFromToVia;
        double distanceViaToFinalCity;

        // Take distances as input
        System.out.print("Enter distance from starting city to intermediate city in miles: ");
        distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from intermediate city to destination in miles: ");
        distanceViaToFinalCity = input.nextDouble();

        // Create variables for travel time in minutes
        int timeFromToVia;
        int timeViaToFinalCity;

        // Take travel time as input
        System.out.print("Enter travel time for first journey in hours: ");
        int firstHours = input.nextInt();

        System.out.print("Enter travel time for first journey in minutes: ");
        int firstMinutes = input.nextInt();

        System.out.print("Enter travel time for second journey in hours: ");
        int secondHours = input.nextInt();

        System.out.print("Enter travel time for second journey in minutes: ");
        int secondMinutes = input.nextInt();

        // Convert travel time into minutes
        int minutesPerHour = 60;

        timeFromToVia = firstHours * minutesPerHour + firstMinutes;
        timeViaToFinalCity = secondHours * minutesPerHour + secondMinutes;

        // Calculate total distance and time
        double totalDistance = distanceFromToVia +
                               distanceViaToFinalCity;

        int totalTime = timeFromToVia + timeViaToFinalCity;

        // Display travel details
        System.out.println("The Total Distance travelled by " + name +
                           " from " + fromCity + " to " + toCity +
                           " via " + viaCity + " is " + totalDistance +
                           " miles and the Total Time taken is " +
                           totalTime + " minutes");

        input.close();
    }
}

