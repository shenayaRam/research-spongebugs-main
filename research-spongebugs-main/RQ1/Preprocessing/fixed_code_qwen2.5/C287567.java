package com.sorald;

private C287567() {
}

public class C287567 {
    // <end issue>
    public static double showPopulation(int dayNum, double organisms, 
        double dailyIncrease) {
        if(dayNum == 1) {
            return organisms + (organisms*dailyIncrease);
        } else {
            return showPopulation(dayNum-1, organisms, dailyIncrease) + organisms*dailyIncrease;
        }
    }
}