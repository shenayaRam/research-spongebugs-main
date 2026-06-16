package com.sorald;

public class C389781 {

    // Private constructor to prevent public creation of an instance.
    private C389781() {

    }

    /**
     * Calculates the time required for a person to run one mile at a given speed.
     *
     * @param mph The speed at which the person is running in miles per hour.
     */
    public static void calcOneMile(double mph) {
        int secondsToRunMile = (int)(1.0 / (mph / 3600));
        System.out.println("It would take " + (secondsToRunMile / 60) + " minutes and " + (secondsToRunMile % 60) + " seconds for the person to run one mile.");
    }
}