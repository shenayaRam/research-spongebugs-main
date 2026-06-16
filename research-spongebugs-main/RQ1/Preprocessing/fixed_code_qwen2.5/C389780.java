package com.sorald;
public class C389780{
    private static void calcOneMile(double mph)
    {
        double oneMile =  60 / mph;
        int oneMileMins = (int)oneMile;
        double oneMileFraction = oneMile % 1;
        int oneMileSecs = (int)(oneMileFraction * 60);
        System.out.println("It would take " + oneMileMins + " minutes and " + oneMileSecs + " seconds for the person to run one mile.");
    }

    public C389780() {
        // Private constructor is not necessary as there are no fields to initialize
    }
}