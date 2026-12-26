package com.capgemini.training.controlflow.level3;
/**
 * Finds the day of the week for a date passed via command-line arguments.
 *
 * @author Kaamya
 * @since 23-12-2026
 */
public class DayOfWeek {
    public static void main(String[] args) {
        // Parse command-line arguments for month (m), day (d), and year (y)
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Compute intermediate values using the Gregorian calendar formulas
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + 31 * m0 / 12) % 7;

        // Print the resulting day of the week (0 = Sunday, 1 = Monday, etc.)
        System.out.println("Day of the week (0=Sun, 1=Mon, ..., 6=Sat): " + d0);
    }
}
