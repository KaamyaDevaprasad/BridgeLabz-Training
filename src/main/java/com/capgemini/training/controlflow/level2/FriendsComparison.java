package com.capgemini.training.controlflow.level2;
import java.util.Scanner;
/**
 * Finds youngest and tallest friend.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class FriendsComparison {
    public static void main(String[] args) {

        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Get ages of three friends
        int amarAge = input.nextInt();
        int akbarAge = input.nextInt();
        int anthonyAge = input.nextInt();

        // Get heights of three friends
        double amarHeight = input.nextDouble();
        double akbarHeight = input.nextDouble();
        double anthonyHeight = input.nextDouble();

        // Find the youngest friend
        if (amarAge < akbarAge && amarAge < anthonyAge) {

            // Print Amar as youngest
            System.out.println("Amar is the youngest");

        } else if (akbarAge < amarAge && akbarAge < anthonyAge) {

            // Print Akbar as youngest
            System.out.println("Akbar is the youngest");

        } else if (anthonyAge < amarAge && anthonyAge < akbarAge) {

            // Print Anthony as youngest
            System.out.println("Anthony is the youngest");

        } else {

            // Print if there is a tie
            System.out.println("There is a tie for the youngest");
        }

        // Find the tallest friend
        if (amarHeight > akbarHeight && amarHeight > anthonyHeight) {

            // Print Amar as tallest
            System.out.println("Amar is the tallest");

        } else if (akbarHeight > amarHeight && akbarHeight > anthonyHeight) {

            // Print Akbar as tallest
            System.out.println("Akbar is the tallest");

        } else if (anthonyHeight > amarHeight && anthonyHeight > akbarHeight) {

            // Print Anthony as tallest
            System.out.println("Anthony is the tallest");

        } else {

            // Print if there is a tie
            System.out.println("There is a tie for the tallest");
        }

        // Close the Scanner Stream
        input.close();
    }
}
