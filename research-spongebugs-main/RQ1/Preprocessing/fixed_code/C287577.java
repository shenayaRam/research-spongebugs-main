package com.sorald;

public class C287577 {
    // The following code is complete and does not contain issues: <end issue>

    public static double showPopulation(int totalDay, int days, double organisms, 
            double dailyIncrease)  {
        if (days == totalDay) {
            return organisms;
        }
        else {
            organisms += organisms * dailyIncrease;
            return showPopulation(totalDay, ++days, organisms, dailyIncrease);
        }

    }
}