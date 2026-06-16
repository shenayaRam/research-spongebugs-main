package com.sorald;
public class C287577{
public static double showPopulation(int totalDay,int days, double organisms, 
            double dailyIncrease)  {
        if(days == totalDay) {
            return organisms;
        }
        else{
            organisms+=organisms*dailyIncrease;
            return showPopulation(totalDay,++days, organisms, dailyIncrease);
        }

    }

}
