package com.sorald;
public class C389781{
private static void calcOneMile(double mph)
{
    int secondsToRunMile = (int)(1.0 / (mph / 3600));
    System.out.println("It would take " + (secondsToRunMile / 60) + " minutes and " + (secondsToRunMile % 60) + " seconds for the person to run one mile.");
}

}
