package com.sorald;
public class C346321{

    private final int hours;
    private final int minutes;
    private final int seconds;

    // Private constructor for initialization
    private C346321(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    public static boolean validTime(int hours, int minutes, int seconds) {
        return hours <= 24 && minutes <= 60 && seconds <= 60; // Corrected constructor
    }
}